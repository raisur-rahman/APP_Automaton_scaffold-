package config;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.*;

/** Loads test credentials (valid/invalid) from JSON. */
public final class CredentialsStore {

    private final List<Cred> valid;
    private final List<Cred> invalid;

    private CredentialsStore(List<Cred> valid, List<Cred> invalid) {
        this.valid = valid != null ? valid : Collections.emptyList();
        this.invalid = invalid != null ? invalid : Collections.emptyList();
    }

    /** Load from -Dcreds.path=<file.json> or classpath resource credentials.json */
    public static CredentialsStore load(String filePathOrNull) {
        String override = (filePathOrNull != null && !filePathOrNull.isBlank())
                ? filePathOrNull
                : System.getProperty("creds.path", "").trim();

        try {
            if (!override.isEmpty()) {
                try (Reader r = new FileReader(override)) {
                    Root root = new Gson().fromJson(r, Root.class);
                    return new CredentialsStore(root.valid, root.invalid);
                }
            }
            try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream("credentials.json")) {
                if (is == null) {
                    throw new RuntimeException("credentials.json not found on classpath. Put it in src/test/resources/ or pass -Dcreds.path=...");
                }
                try (Reader r = new InputStreamReader(is)) {
                    Root root = new Gson().fromJson(r, Root.class);
                    return new CredentialsStore(root.valid, root.invalid);
                }
            }
        } catch (IOException | JsonSyntaxException e) {
            throw new RuntimeException("Failed to load credentials -> " + e.getMessage(), e);
        }
    }

    // ---- Access helpers ----

    public List<Cred> getValidAll()   { return valid; }
    public List<Cred> getInvalidAll() { return invalid; }

    public Optional<Cred> getValidByLabel(String label) {
        return valid.stream().filter(c -> label.equalsIgnoreCase(c.label)).findFirst();
    }

    public Optional<Cred> getInvalidByLabel(String label) {
        return invalid.stream().filter(c -> label.equalsIgnoreCase(c.label)).findFirst();
    }

    public Optional<Cred> anyValid()   { return valid.isEmpty() ? Optional.empty() : Optional.of(valid.get(0)); }
    public Optional<Cred> anyInvalid() { return invalid.isEmpty() ? Optional.empty() : Optional.of(invalid.get(0)); }

    public Optional<Cred> randomValid() {
        return valid.isEmpty() ? Optional.empty() : Optional.of(valid.get(new Random().nextInt(valid.size())));
    }

    public Optional<Cred> randomInvalid() {
        return invalid.isEmpty() ? Optional.empty() : Optional.of(invalid.get(new Random().nextInt(invalid.size())));
    }

    // ---- Data types ----
    private static class Root {
        List<Cred> valid;
        List<Cred> invalid;
    }

    public static class Cred {
        public String label;
        public String email;
        public String password;

        @Override
        public String toString() {
            return "Cred{label='" + label + "', email='" + email + "'}";
        }
    }
}
