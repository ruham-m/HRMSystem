package hrm.model;

public enum Gender {
    MALE, FEMALE, OTHER;

    public static Gender from(String s) {
        if (s == null) return OTHER;
        switch (s.trim().toUpperCase()) {
            case "M": case "MALE":   return MALE;
            case "F": case "FEMALE": return FEMALE;
            default: return OTHER;
        }
    }
}
