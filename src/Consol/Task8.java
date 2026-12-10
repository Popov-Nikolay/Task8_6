package Consol;

public class Task8 {
    public static InputArgs parseCmdArgs(String[] args) {
        InputArgs res = new InputArgs();
        String positional1 = null, positional2 = null;

        for (int i = 0; i < args.length; i++) {
            String a = args[i];
            if (a.equals("-i") || a.equals("src/text.txt")) {
                if (i + 1 >= args.length) throw new IllegalArgumentException("Нет значения после " + a);
                res.inputFile = args[++i];
            } else if (a.startsWith("src/text.txt")) {
                res.inputFile = a.substring("src/text.txt".length());
            } else if (a.equals("-o") || a.equals("src/text.txt")) {
                if (i + 1 >= args.length) throw new IllegalArgumentException("Нет значения после " + a);
                res.outputFile = args[++i];
            } else if (a.startsWith("src/text.txt")) {
                res.outputFile = a.substring("src/text.txt".length());
            } else if (!a.startsWith("-")) {
                if (positional1 == null) positional1 = a;
                else if (positional2 == null) positional2 = a;
                else throw new IllegalArgumentException("Лишний аргумент: " + a);
            } else {
                throw new IllegalArgumentException("Неизвестный параметр: " + a);
            }
        }
        if (res.inputFile == null) res.inputFile = positional1;
        if (res.outputFile == null) res.outputFile = positional2;
        return res;
    }

    public static void main(String[] args) {
        try {
            InputArgs ia = parseCmdArgs(args);
            if (ia.inputFile == null || ia.outputFile == null) {
                System.err.println("Использование: java Consol.Task8 -i src/text.txt -o src/text.txt");
                System.exit(1);
            }
            int[][] src = Consol.Main.readMatrix(ia.inputFile);
            int[][] result = Consol.Main.removeDuplicateColumns(src);
            Main.writeMatrix(ia.outputFile, result);
            System.out.println("Готово. Записано в " + ia.outputFile);
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.exit(1);
        }
    }
}