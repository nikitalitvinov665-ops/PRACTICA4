public class Main {
    public static void main(String[] args) {
        // 1) Создать переменную с любимым временем года и распечатать информацию
        Season favoriteSeason = Season.SUMMER;
        System.out.println("Мое любимое время года: " + favoriteSeason.getName());
        System.out.println("Средняя температура: " + favoriteSeason.getAverageTemp() + "°C");
        System.out.println("Описание: " + favoriteSeason.getDescription());
        System.out.println();

        // 2) Использование метода с оператором switch
        System.out.println("Проверка времени года:");
        Season.printSeasonMessage(favoriteSeason);
        System.out.println();

        // 3-5) Уже реализовано в перечислении

        // 6) В цикле распечатать все времена года, среднюю температуру и описание
        System.out.println("Все времена года:");
        for (Season season : Season.values()) {
            System.out.println("Время года: " + season.getName() +
                    ", Средняя температура: " + season.getAverageTemp() + "°C" +
                    ", Описание: " + season.getDescription());
        }
    }
}