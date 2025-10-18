package tw.idv.hunterflag.utiliity;

public class StringUtil {
    /**
     * 在【原字串】以【填充字串】填補到【指定長度】
     * @param pOriginalString   原字串
     * @param pLength           填補完的指定長度
     * @param pFillingString    填補用的字串
     * @param pLeft             填充位置：true 在原字串左側, false 在右側
     * @return                  新字串
     * @implNote
     * @apiNote
     * <br/>
     * 1. 指定長度比原字串長度短時，直接傳回原字串
     * @email HunteFlag@gmail.com
     * @author HunteFlag@gmail.com
     * @since 2025-10-18
     */
    public static String padding(String pOriginalString, Integer pLength, String pFillingString, Boolean pLeft ){
        String newString = "";
        StringBuilder strPadding = new StringBuilder();
        int paddingLength = pLength - pOriginalString.length() ;

        if (paddingLength <= 0) {
            return pOriginalString ;
        } else {
            int fillCounter = paddingLength / pFillingString.length() ;
            int lastIndex = paddingLength % pFillingString.length() ;
            for (int i=0; i<fillCounter; i++){
                strPadding.append(pFillingString);
            }
            if (lastIndex > 0){
                strPadding.append(pFillingString.substring(0, lastIndex));
            }

            if (pLeft){
                newString = strPadding.toString() + pOriginalString ;
            }else{
                newString = pOriginalString + strPadding.toString() ;
            }
        }

        return newString;
    }
    public static void main(String[] args){
        String originalString = "0123456789";
        int afterLength = 30;
        String fillingString = "ab";
        String newString = padding(originalString, afterLength, fillingString, true);
        System.out.println(newString);
        assert
    }
}
