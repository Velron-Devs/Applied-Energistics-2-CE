package appeng.integration.modules.occultism.client.demon;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class JsonModelLoader {
    private JsonModelLoader() {
    }

    public static LayerDefinition load(String name) {
        return build(read(name));
    }

    public static List<String[]> bones(String name) {
        List<String[]> out = new ArrayList<>();

        for (JsonElement element : read(name).getAsJsonArray("bones")) {
            JsonObject bone = element.getAsJsonObject();
            out.add(new String[] { bone.get("name").getAsString(),
                    bone.get("parent").isJsonNull() ? null : bone.get("parent").getAsString() });
        }

        return out;
    }

    private static JsonObject read(String name) {
        String path = "/assets/ae2/models/entity/" + name + ".json";

        try (InputStream in = JsonModelLoader.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException("No model " + path);
            } else {
                return JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
            }
        } catch (IOException e) {
            throw new IllegalStateException("Can't read " + path, e);
        }
    }

    private static LayerDefinition build(JsonObject json) {
        MeshDefinition mesh = new MeshDefinition();
        Map<String, PartDefinition> parts = new HashMap<>();

        for (JsonElement element : json.getAsJsonArray("bones")) {
            JsonObject bone = element.getAsJsonObject();
            String name = bone.get("name").getAsString();
            PartDefinition parent = bone.get("parent").isJsonNull() ? mesh.getRoot()
                    : parts.get(bone.get("parent").getAsString());
            CubeListBuilder cubes = CubeListBuilder.create();

            for (JsonElement cubeElement : bone.getAsJsonArray("cubes")) {
                JsonObject cube = cubeElement.getAsJsonObject();
                float[] origin = floats(cube.getAsJsonArray("origin"));
                float[] size = floats(cube.getAsJsonArray("size"));
                JsonArray uv = cube.getAsJsonArray("uv");
                cubes.texOffs(uv.get(0).getAsInt(), uv.get(1).getAsInt()).addBox(origin[0], origin[1], origin[2],
                        size[0], size[1], size[2]);
            }

            float[] pivot = floats(bone.getAsJsonArray("pivot"));
            float[] rotation = floats(bone.getAsJsonArray("rotation"));
            parts.put(
                    name,
                    parent.addOrReplaceChild(
                            name,
                            cubes,
                            PartPose.offsetAndRotation(
                                    pivot[0],
                                    pivot[1],
                                    pivot[2],
                                    rotation[0] * (float) (Math.PI / 180.0),
                                    rotation[1] * (float) (Math.PI / 180.0),
                                    rotation[2] * (float) (Math.PI / 180.0))));
        }

        JsonArray texture = json.getAsJsonArray("texture");
        return LayerDefinition.create(mesh, texture.get(0).getAsInt(), texture.get(1).getAsInt());
    }

    private static float[] floats(JsonArray array) {
        float[] out = new float[array.size()];

        for (int i = 0; i < out.length; i++) {
            out[i] = array.get(i).getAsFloat();
        }

        return out;
    }
}
