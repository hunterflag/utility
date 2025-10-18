package tw.idv.hunterflag.utility;

public class StringUtil {
    /**
     * 在【原字串】以【填充字串】填補到【指定長度】
     * @param pOriginalString   【原字串】
     * @param pLength           填補後的【指定長度】
     * @param pFillingString    填補用的【填充字串】
     * @param pSide             填充位置：true 在原字串左側, false 在右側; 省略時, 預設左側
     * @return                  填補完的新字串 (【原字串】不改變)
     * @implNote
     * 1. 【指定長度】比【原字串】長度短時，直接傳回【原字串】<br/>
     * @author HunteFlagTester@gmail.com
     * @since 2025-10-18
     */
    public static String padding(String pOriginalString, Integer pLength, String pFillingString, Boolean pSide ){
        String newString = "";
            StringBuilder strPadding = new StringBuilder();
            int paddingLength = pLength - pOriginalString.length() ;

            if (paddingLength <= 0) {
                    return pOriginalString ;
                } else {
                    // 建立填補字串
                    int fillCounter = paddingLength / pFillingString.length() ;
                    int lastIndex   = paddingLength % pFillingString.length() ;
                    for (int i=0; i<fillCounter; i++) {
                        strPadding.append(pFillingString);
                    }
                    if (lastIndex > 0){
                        strPadding.append(pFillingString, 0, lastIndex);
                    }

                    if (pSide){ // true = left side
                        newString = strPadding.toString() + pOriginalString ;
                    }else{      // false = right side
                        newString = pOriginalString + strPadding.toString() ;
                    }
                }

            return newString;
        }

    /**
     * 在【原字串】左側, 以【填充字串】填補到【指定長度】
     * @param pOriginalString   【原字串】
     * @param pLength           填補後的【指定長度】
     * @param pFillingString    填補用的【填充字串】
     * @return                  填補完的新字串
     * @implNote
     * 1. 【指定長度】比【原字串】長度短時，直接傳回【原字串】<br/>
     * @author HunteFlagTester@gmail.com
     * @since 2025-10-18
     */
        public static String padding(String pOriginalString, Integer pLength, String pFillingString) {
            return padding(pOriginalString, pLength, pFillingString, true ) ;
        }

    /**
     * 在【原整數】的左側, 以【填充字串】填補到【指定長度】
     * @param pOriginalInteger  【原整數】
     * @param pLength           填補完的【指定長度】
     * @param pFillingString    填補用的【填充字串】; 省略時, 預設為 *
     * @return                  填補完的新字串 (不是整數)
     * @implNote
     * 1. 【指定長度】比【原整數】長度短時，直接傳回【原整數字串】<br/>
     * @author HunteFlagTester@gmail.com
     * @since 2025-10-18
     */
    public static String padding(Integer pOriginalInteger, Integer pLength, String pFillingString) {
            String pOriginalString = String.valueOf(pOriginalInteger);
            return padding(pOriginalString, pLength, pFillingString, true ) ;
        }

    /**
     * 在【原整數】的左側, 以 * 填補到【指定長度】
     * @param pOriginalInteger  【原整數】
     * @param pLength           填補完的【指定長度】
     * @return                  填補完的新字串 (不是整數)
     * @implNote
     * 1. 【指定長度】比【原整數】長度短時，直接傳回【原整數字串】<br/>
     * @author HunteFlagTester@gmail.com
     * @since 2025-10-18
     */
    public static String padding(Integer pOriginalInteger, Integer pLength) {
            String pOriginalString = String.valueOf(pOriginalInteger);
            String pFillingString = "*";
            return padding(pOriginalString, pLength, pFillingString, true ) ;
        }
/*
        public static void main(String[] args){
            String originalString = "0123456789";
            int afterLength = 30;
            String fillingString = "ab";
            String newString = padding(originalString, afterLength, fillingString, true);
            System.out.println(newString);
        }
  */
}
