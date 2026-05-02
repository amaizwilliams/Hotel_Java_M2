package application.domain.enums;

public enum GuestEnums {

        NUEVO("Huésped nuevo"),
        FRECUENTE("Huésped frecuente"),
        FIJO("Huésped fijo");

        private final String descripcion;

        GuestEnums(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }