public class SwitchDemo {
     static void main(String[] args) {

        Object[] inputs = {42, "Khabib", "Hi", null, 3.14};

        for (Object input : inputs) {
            String result = switch (input) {
                case Integer i -> "Number: " + i;
                case String s when s.length() > 3 -> "Long string: " + s;
                case String s -> "Short string: " + s;
                case null -> "Input is null";
                default -> "Unknown type: " + input.getClass().getSimpleName();
            };

            System.out.println(result);
        }
    }
}
