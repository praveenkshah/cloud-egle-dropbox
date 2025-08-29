import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

class DropboxTeamInfo {
    private static final String ACCESS_TOKEN = "sl.u.AF_FjkE2auJoqaczljTztTphdgMm-ragTXkz5HDdDMwrmG9wZi1Z2myI5uIB8YPV6cGNgvZJu3QGkWWrBp_1olPRJbr8nQzErrexohmSs4J4UG6PUHTaV3ZAyeyWNlvgfYm8qZdUw3uVA8jpBL40UXi3pPn-OBA96rIR-bwP2XOeBq0zNtbRCnttwpSNMNhx15jRvGbxZi0E6wrJhJ34O-xoRGSrhO1wLLCVMGh1KswZqbz1_GsQiOUAOPTRZTQp_NpZty9ARZUpnnHPkj3USdLUIjRlMEDJgGnSZQ6d8xIXXXB6NTnJBzchdkE5adCgjBu2rqiLiX6dYYX2AdTscDka2X2zpdO9yk9Awwecb4Nxa3i-IfkTlKYfCL351xcuEB4C9KTPrNf12i_rJQ7befwW_lKVoAoc9D9UDo1L1CBrFfeEeGAhXcs_Yb5oYSMMxhZ9VgwLIIogLm9tAQb5gmxWYDRsH6phrQ5Tz3u5Ztse-j8J8iFPEIFqxloMLb5bFrRLNyy4nbe_gkp96MKZU0iFKhLcK0u-Xu_qDpBR_Nc-DQT_htU_fpbMfiqQHIEbSYOErCuifu15z4OufEWsnVCZt3yc-D_xBI8ij57NJWV2n90JpjQrJedLgHfkjP53XX6LIlG-KUpOVUFH50urhgTFcF2LR0cIcHXVpA5uGUEzMmHVYARFuyQai7uwCPk_Jbxk651FhwqIooM3A1nH1jEcmnXjrVkIcOHvu5IiiJhTAI9ZDIPv-nnXIR_extwVVXFBVH-QgGnBfw4MWyJtuaUtRmAk9cXoMhxo_ynX4zxOG24UXS9uvBv9BQ0ttavS6qpl4DrB988d7osg8Gr4cFaKtPSe-His1asbQkuLyv6ph7jYrVjC3Ue1SaiIt4yz5AS8kPARGwPki6f01fBDPUyiHp0SAMRZcXNyM2XOEH1LM_SOI4aPGvLeznSoojznc-dFESYGMwxc1sE_8UNR4Nn5HTeILIX8DDDAFf65iOmJdNb9n3mwuHaRnPqTXZ4iJkkATJLS4V5uIVgY4xq1AatxunG9BHcwqJU1pYx-wYvZW7uERuCY8Enqp6uuwMcGeYvMBpc6xKMpj9kMildiyn4IDvob0zkQ2mAAeKQeHWG4Tg";

    public static void main(String[] args) throws Exception {
        URL url = new URL("https://api.dropboxapi.com/2/team/get_info");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", "Bearer " + ACCESS_TOKEN);

        int responseCode = conn.getResponseCode();
        System.out.println("Response Code : " + responseCode);

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String inputLine;
        StringBuilder response = new StringBuilder();
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        System.out.println("Response: " + response.toString());
    }
}
