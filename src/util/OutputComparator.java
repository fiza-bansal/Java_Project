package util;
public final class OutputComparator {
    private OutputComparator(){}
    public static boolean matches(String expected,String actual){
        return normalize(expected).equals(normalize(actual));
    }
    private static String normalize(String s){
        if(s==null)return "";
        StringBuilder b=new StringBuilder();
        for(String line:s.replace("\r","").split("\n")) {
            String t=line.trim();
            if(!t.isEmpty()){if(b.length()>0)b.append('\n');b.append(t.replaceAll("\\s+"," "));}
        }
        return b.toString();
    }
}
