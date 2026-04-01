package composite;

public class Main {
    public static void main(String[] args) {

        File file1 = new File("file1.txt", 10);
        File file2 = new File("file2.txt", 20);

        Directory folder1 = new Directory("Документы");
        Directory folder2 = new Directory("Фото");

        folder1.add(file1);
        folder1.add(file2);

        Directory root = new Directory("Главная папка");
        root.add(folder1);
        root.add(folder2);

        root.display("");

        System.out.println("\nОбщий размер: " + root.getSize() + " KB");
    }
}