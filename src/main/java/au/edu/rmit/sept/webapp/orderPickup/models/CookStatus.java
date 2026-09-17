package au.edu.rmit.sept.webapp.orderPickup.models;

public enum CookStatus {
    NEW_ORDER("newOrder"),
    PREPARING("preparing"),
    READY("ready"),
    PICKED_UP("pickedUp"),
    CANCELLED("cancelled");

    private final String databaseValue;

    CookStatus(String databaseValue) {
        this.databaseValue = databaseValue;
    }

    public String getDatabaseValue() {
        return databaseValue;
    }

    public static CookStatus fromDatabaseValue(String value) {
        if (value == null) {
            return null;
        }

        for (CookStatus status : values()) {
            if (status.databaseValue.equalsIgnoreCase(value)) {
                return status;
            }
        }

        throw new IllegalArgumentException(
                "Unknown cook status: " + value
        );
    }
}