public abstract class check {
    String sort(String s)
    {
        char ch[]=s.toCharArray();
        Arrays.sort(ch);
        return String.valueOf(ch);
    }
    public static void main(String[] args) {
        System.out.println(sort(hello));
    }
}
