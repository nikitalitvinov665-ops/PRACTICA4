public enum Season {
    WINTER("Зима", -10.5, "Холодное время года"),
    SPRING("Весна", 8.2, "Холодное время года"),
    SUMMER("Лето", 22.7, "Теплое время года"),
    AUTUMN("Осень", 7.4, "Холодное время года");

    private final String name;
    private final double averageTemp;
    private final String description;

    // Конструктор
    Season(String name, double averageTemp, String description) {
        this.name = name;
        this.averageTemp = averageTemp;
        this.description = description;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public double getAverageTemp() {
        return averageTemp;
    }

    public String getDescription() {
        return description;
    }

    // Переопределенный метод getDescription для Лета
    @Override
    public String toString() {
        return getDescription();
    }

    // Метод для проверки времени года
    public static void printSeasonMessage(Season season) {
        switch (season) {
            case SUMMER:
                System.out.println("Я люблю лето");
                break;
            case WINTER:
                System.out.println("Я люблю зиму");
                break;
            case SPRING:
                System.out.println("Я люблю весну");
                break;
            case AUTUMN:
                System.out.println("Я люблю осень");
                break;
        }
    }
}