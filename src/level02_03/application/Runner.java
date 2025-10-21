package level02_03.application;

import annotations.JsonSerializable;
import level02_03.model.*;

import java.io.File;
import java.io.FileWriter;
import java.lang.reflect.Field;
import java.util.List;

public class Runner {

    public void runChampionship() {

        System.out.println("🍸 Welcome to the Cordoban International Cocktail Championship 🍸\n");
        System.out.println("Location: Córdoba, Argentina 🇦🇷");
        System.out.println("Before we meet our contestants, let's explain the basics:");
        System.out.println("- Fernet: a strong herbal liqueur, dark and bitter, loved in Córdoba.");
        System.out.println("- Coke: the classic soda used to balance Fernet’s bitterness.");
        System.out.println("- Pritty: a local lemon soda, perfect for mixing with wine in the famous 'Pritiado'.");
        System.out.println("- And always... +2 ice cubes 🧊🧊\n");

        System.out.println("Meet tonight’s four finalists:\n");

        List<Contestant> contestants = List.of(
                new Contestant("Carlos", "Kari_Ciú", Category.FERNANDO_CARINOSO,
                        "\"He never made it sober, yet someone always raised his hand for the toast.\""),
                new Contestant("Sergio", "Muñeco", Category.FERNANDO_PARETO,
                        "\"Talented, but always loses focus telling stories.\""),
                new Contestant("Alberto", "Stradivarium", Category.FERNANDO_RASPOSO,
                        "\"A work of art that nobody remembers the taste of.\""),
                new Contestant("Luciano", "Osito", Category.PRITIADO_FEUDAL,
                        "\"His hands were made for hugging, not for measuring.\"")
        );

        for (int i = 0; i < contestants.size(); i++) {
            Contestant c = contestants.get(i);
            System.out.println((i + 1) + "️⃣ " + c.getNickname() + " – " + c.getPresentationPhrase());
            System.out.println("    → Competes with " + c.getCategory());
            System.out.println();
        }

        Contestant winner = contestants.get(3);
        int score = 98;
        Result result = new Result(winner, "Best balance between strength and tenderness", score);

        System.out.println("--- RESULT ---");
        System.out.println("🏅 Winner: " + winner.getName() + " \"" + winner.getNickname()
                + "\" with " + winner.getCategory().getDisplayName());
        System.out.println("Score: " + score);

        try {
            serializeJsonIfAnnotated(result);
        } catch (Exception e) {
            System.err.println("Error serializing JSON: " + e.getMessage());
        }
    }

    private void serializeJsonIfAnnotated(Object obj) throws Exception {
        Class<?> clazz = obj.getClass();
        if (!clazz.isAnnotationPresent(JsonSerializable.class)) {
            System.out.println("Class not annotated with @JsonSerializable.");
            return;
        }

        JsonSerializable meta = clazz.getAnnotation(JsonSerializable.class);
        File dir = new File(meta.directory());
        if (!dir.exists() && !dir.mkdirs())
            throw new IllegalStateException("Cannot create directory");

        String path = meta.directory() + "/" + clazz.getSimpleName() + ".json";
        try (FileWriter w = new FileWriter(path)) {
            w.write("{\n");
            for (Field f : clazz.getDeclaredFields()) {
                f.setAccessible(true);
                Object v = f.get(obj);
                if (v == null) continue;
                if (isPrimitiveOrString(v)) {
                    w.write("  \"" + f.getName() + "\": " + jsonValue(v) + ",\n");
                } else {
                    w.write("  \"" + f.getName() + "\": {\n");
                    for (Field nf : v.getClass().getDeclaredFields()) {
                        nf.setAccessible(true);
                        w.write("    \"" + nf.getName() + "\": " + jsonValue(nf.get(v)) + ",\n");
                    }
                    w.write("  },\n");
                }
            }
            w.write("}\n");
        }
        System.out.println("JSON file generated: " + path);
    }

    private boolean isPrimitiveOrString(Object v) {
        return v instanceof String || v instanceof Number ||
                v instanceof Boolean || v.getClass().isEnum();
    }

    private String jsonValue(Object v) {
        if (v == null) return "null";
        if (v instanceof Number || v instanceof Boolean) return v.toString();
        if (v.getClass().isEnum()) return "\"" + v.toString() + "\"";
        return "\"" + v.toString().replace("\"", "\\\"") + "\"";
    }
}
