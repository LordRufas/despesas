package com.petproject.despesas.Repository;

import com.petproject.despesas.Dto.Generic.*;
import org.springframework.beans.factory.annotation.Value;

import java.sql.*;
import java.util.ArrayList;

@org.springframework.stereotype.Repository
public class BaseRepository {

    @Value("${spring.datasource.dbUrl}")
    private String dbUrl;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    public StoreProcedureResponse executeSP(String query, ArrayList<DatabaseInput> inputParameters, ArrayList<DatabaseOutput> outputParameters){
        Connection conn = null;
        CallableStatement cstmt = null;
        try {

            conn = DriverManager.getConnection(this.dbUrl, this.username, this.password);

            cstmt = conn.prepareCall(query);

            int index = 0;

            for(DatabaseInput input : inputParameters){
                switch(input.getType()){
                    case DatabaseInputType.VARCHAR:
                        cstmt.setString(index +1, input.getValue().toString());
                        index ++;
                        break;
                    case DatabaseInputType.NUMBER:
                        cstmt.setInt(index +1, Integer.parseInt(input.getValue().toString()));
                        index ++;
                        break;
                    case DatabaseInputType.DATE:
                        cstmt.setDate(index +1, (Date) input.getValue());
                        index ++;
                        break;
                    case DatabaseInputType.DOUBLE:
                        cstmt.setDouble(index +1, (Double) input.getValue());
                        index ++;
                        break;
                    default:
                        break;

                }

            }

            cstmt.registerOutParameter(index +1, Types.NUMERIC);//status code
            index ++;
            cstmt.registerOutParameter(index +1, Types.VARCHAR); // status message
            index ++;
            int outputIndex = index;


            if(!outputParameters.isEmpty()){
                for(DatabaseOutput output : outputParameters){
                    switch(output.getType()){
                        case DatabaseInputType.VARCHAR:
                            cstmt.registerOutParameter(index +1, Types.VARCHAR);
                            index ++;
                            break;
                        case DatabaseInputType.NUMBER:
                            cstmt.registerOutParameter(index +1, Types.NUMERIC);
                            index ++;
                            break;
                        case DatabaseInputType.DOUBLE:
                            cstmt.registerOutParameter(index +1, Types.DOUBLE);
                            index ++;
                            break;
                        case DatabaseInputType.DATE:
                            cstmt.registerOutParameter(index +1, Types.DATE);
                            index ++;
                            break;
                        default:
                            break;

                    }

                }
            }


            cstmt.execute();


            StoreProcedureResponse databaseResponse = new StoreProcedureResponse(cstmt.getInt(inputParameters.size() +1), cstmt.getString(inputParameters.size() +2));

            if(!outputParameters.isEmpty()){
                for(int i = 1; i <= outputParameters.size(); i++) {
                    databaseResponse.addExtraData(cstmt.getString(i + outputIndex));

                }

            }

            return databaseResponse;

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            return new StoreProcedureResponse(500, "Internal Server Error: " + e.getMessage());
        } finally {
            try {
                if(cstmt != null)
                    cstmt.close();
                if(conn != null)
                    conn.close();
            } catch (SQLException e) {
                System.out.println("Exception: " + e.getMessage());
            }
        }
    }

    public ArrayList<Row> executeViewAndReturnRows(String query){
        return ConvertResponseToRows(executeViewAndReturnColumns(query).getColumns());
    }


    public ViewResponse executeViewAndReturnColumns(String query){
        Connection conn = null;
        CallableStatement cstmt = null;
        ViewResponse response = new ViewResponse();

        try  {
            conn = DriverManager.getConnection(this.dbUrl, this.username, this.password);

            cstmt = conn.prepareCall(query);

            boolean hasResult = cstmt.execute();

            if (hasResult) {
                ResultSet rs = cstmt.getResultSet();
                ResultSetMetaData meta = rs.getMetaData();
                int cols = meta.getColumnCount();

                while (rs.next()) {
                    for (int i = 1; i <= cols; i++) {
                        response.addData(meta.getColumnName(i), rs.getString(i));
                    }
                }

                rs.close();
            }

            cstmt.close();

            return response;

        } catch (SQLException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            try {
                if(cstmt != null)
                    cstmt.close();
                if(conn != null)
                    conn.close();
            } catch (SQLException e) {
                System.out.println("Exception: " + e.getMessage());
            }
        }

        return null;

    }

    public void saveLog(String username, String input, String output){
        Connection conn = null;
        CallableStatement cstmt = null;
        try {

            conn = DriverManager.getConnection(this.dbUrl, this.username, this.password);

            cstmt = conn.prepareCall("{call saveLog(?, ?, ?, ?, ?)}");

            cstmt.setString(1, username);
            cstmt.setString(2, input);
            cstmt.setString(3, output);

            cstmt.execute();

        } catch (Exception e) {
            System.out.println("Exception when saving logs to the database: " + e.getMessage());

        } finally {
            try {
                if(cstmt != null)
                    cstmt.close();
                if(conn != null)
                    conn.close();
            } catch (SQLException e) {
                System.out.println("Generic error when saving logs to the database: " + e.getMessage());
            }
        }


    }


    private ArrayList<Row> ConvertResponseToRows(ArrayList<Column> columns){
        ArrayList<Row> rows = new ArrayList<>();

        if(columns == null || columns.size() == 0)
            return rows;

        for(int i = 0; i< columns.get(0).getData().size(); i++){
            Row row = new Row();
            for(Column col : columns){
                Cell cell = col.getData().get(i) != null ?
                        new Cell(col.getData().get(i)) : new Cell(null);
                row.addCell(cell);
            }
            rows.add(row);

        }



        return rows;
    }
}
