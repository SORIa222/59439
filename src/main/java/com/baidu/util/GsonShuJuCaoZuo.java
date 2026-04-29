package com.baidu.util;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.*;

public class GsonShuJuCaoZuo {

    private File data = new File("D:\\save_data\\data.json");
    private File profitData = new File("D:\\save_data\\profit.json");

    public GsonShuJuCaoZuo() throws IOException {
        data.getParentFile().mkdirs();
        if (!data.exists()) {
            data.createNewFile();
        }
        if (!profitData.exists()) {
            profitData.createNewFile();
        }

    }

    /**
     * 从文件读出序列化数据， 转换成一个对象
     * @param token
     * @return
     */
    Gson gson = new Gson();
    public Object readObject(TypeToken token) {
        // 2. 声明字符串存储文件全部内容
        StringBuilder fileContent = new StringBuilder();
        // try-with-resources：自动关闭流，无需手动close()
        try (FileReader reader = new FileReader(data);
             BufferedReader br = new BufferedReader(reader)) {
            // 逐行读取文件，拼接成完整字符串
            String line;
            while ((line = br.readLine()) != null) {
                fileContent.append(line);
            }
            // ✅ 最终结果：文件的所有内容（完整JSON字符串）
            String json = fileContent.toString();
            System.out.println("文件全部内容：" + json);
            return new Gson().fromJson(json, token.getType());
        } catch (IOException e) {
            // 捕获文件不存在、权限不足等IO异常
            e.printStackTrace();
        }
        return null;
    }


    public void writeObject(Object obj){
        try (FileWriter writer = new FileWriter(data)){
            String json = new Gson().toJson(obj);
            writer.write(json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void writeProfitData(com.baidu.pojo.CaiDian caiDian) {
        try (FileWriter writer = new FileWriter(profitData)) {
            ProfitData pd = new ProfitData(caiDian.getTotalSales(), caiDian.getTotalCost());
            String json = new Gson().toJson(pd);
            writer.write(json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void readProfitData(com.baidu.pojo.CaiDian caiDian) {
        StringBuilder fileContent = new StringBuilder();
        try (FileReader reader = new FileReader(profitData);
             BufferedReader br = new BufferedReader(reader)) {
            String line;
            while ((line = br.readLine()) != null) {
                fileContent.append(line);
            }
            String json = fileContent.toString();
            if (!json.isEmpty()) {
                ProfitData pd = new Gson().fromJson(json, ProfitData.class);
                caiDian.setTotalSales(pd.getTotalSales());
                caiDian.setTotalCost(pd.getTotalCost());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static class ProfitData {
        private double totalSales;
        private double totalCost;

        public ProfitData() {}

        public ProfitData(double totalSales, double totalCost) {
            this.totalSales = totalSales;
            this.totalCost = totalCost;
        }

        public double getTotalSales() {
            return totalSales;
        }

        public void setTotalSales(double totalSales) {
            this.totalSales = totalSales;
        }

        public double getTotalCost() {
            return totalCost;
        }

        public void setTotalCost(double totalCost) {
            this.totalCost = totalCost;
        }
    }

}
