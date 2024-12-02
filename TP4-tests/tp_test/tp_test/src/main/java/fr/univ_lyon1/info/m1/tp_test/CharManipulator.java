package fr.univ_lyon1.info.m1.tp_test;

public class CharManipulator implements ICharManipulator{
    @Override
    public String invertOrder(String s) {
        String res="";
        for(int i=s.length()-1;i>=0;i--){
            res= res + s.charAt(i);
        }

        //StringBuilder sb = new StringBuilder(s);
        return res;
    }

    @Override
    public String invertCase(String s) {
        String res = "";
        for(int i=0;i<s.length();i++){
            if(Character.isLowerCase(s.charAt(i))){
                res = res + Character.toUpperCase(s.charAt(i));
            }else{
                res = res + Character.toLowerCase(s.charAt(i));
            }
        }
        return res;
    }
    @Override
    public String removePattern(String s, String pattern){
        for(int i=0;i<s.length()-1;i++) {
            String pattern_a_surveille = "";
            int taille_a_verifier = i + pattern.length();

            for (int j = i; j < taille_a_verifier; j++) {
                if (j < s.length()) {
                    pattern_a_surveille = pattern_a_surveille + s.charAt(j);
                }
            }


            if (pattern_a_surveille.equals(pattern)) {

                    s=s.replace( pattern,"");
                    i=-1;
            }

        }
        return s;
    }
}

