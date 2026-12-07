package unidad_9;

public enum Jornada {
    DIURNA("De 6am a 6pm"), NOCTURNA("De 6pm a 6am");

    private final String horario;

    Jornada(String horario){this.horario = horario;}

    public String getHorario(){return this.horario;}

}
