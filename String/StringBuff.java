public class StringBuff {
    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Omkar");
        System.out.println(sb.capacity());

        System.out.println(sb.length());

        sb.append(" Phapal");
        System.out.println(sb);

        String str = sb.toString();
        System.out.println(str);

        sb.reverse();
        System.out.println(sb);
        
    }
}
