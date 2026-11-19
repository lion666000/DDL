import java.sql.*;

Scanner sc = new Scanner(System.in);
void main() {
    String url = "jdbc:mysql://localhost/pujcovna aut";
    String username = "root";
    String password = "";

    System.out.println("Hello World");

    while (true) {
        System.out.println("1 -> Vytvořit tabulku");
        System.out.println("2 -> Přidat základní data tabulky");
        System.out.println("3 -> Vyhledávání");
        System.out.println("4 -> Změnit datový typ roku výroby");
        System.out.println("5 -> Smazat tabulku");

        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice) {
            case 1:
                System.out.println("1");

                try (Connection conn = DriverManager.getConnection(url, username, password);
                     Statement stmt = conn.createStatement()) {
                    System.out.println("Připojení k databázi bylo úspěšné!");
                    // Vytvoření nové tabulky
                    String createTableSQL = """
                    CREATE TABLE IF NOT EXISTS auta (
                        id_auto INT AUTO_INCREMENT PRIMARY KEY,
                        spz VARCHAR(50) NOT NULL,
                        model VARCHAR(50) NOT NULL,
                        rok_vyroby INT NOT NULL,
                        najeto INT NOT NULL
                        )
                    """;
                    stmt.executeUpdate(createTableSQL);
                    System.out.println("Tabulka 'oddeleni' byla vytvořena.");
                } catch (SQLException e) {
                    System.err.println("Nastala chyba při práci s databází.");
                    e.printStackTrace();
                }

                //sloupec barva

                try (Connection conn = DriverManager.getConnection(url, username, password);
                     Statement stmt = conn.createStatement()) {
                    System.out.println("Připojení k databázi bylo úspěšné!");

                    String alterTableSQL = "ALTER TABLE auta ADD COLUMN barva VARCHAR(50)";
                    stmt.executeUpdate(alterTableSQL);
                    System.out.println("Do tabulky 'auta' byl přidán sloupec 'barva'.");
                } catch (SQLException e) {
                    System.err.println("Nastala chyba při práci s databází.");
                    e.printStackTrace();
                }

                break;
            case 2:
                System.out.println("2");

                System.out.println("1 -> Manuální přidání auta");
                System.out.println("2 -> Přednastavení bez barev");
                System.out.println("3 -> Přednastavení s barvamy");

                int choice2 = sc.nextInt();
                sc.nextLine();

                switch(choice2) {
                    case 1:
                        System.out.println("1");
                        System.out.println("Psychopate");
                        break;
                    case 2:
                        System.out.println("2");
                        try (Connection conn = DriverManager.getConnection(url, username, password)) {
                            System.out.println("Připojení k databázi bylo úspěšné!");
                            String příkazINSERT = "INSERT INTO auta (spz, model, rok_vyroby, najeto) VALUES (?, ?, ?, ?)";
                            try (PreparedStatement insertStmt = conn.prepareStatement(příkazINSERT)) {

                                insertStmt.setString(1, "6S58E7");
                                insertStmt.setString(2, "Rer");
                                insertStmt.setInt(3, 1999);
                                insertStmt.setInt(4, 2899899);
                                insertStmt.executeUpdate();

                                insertStmt.setString(1, "58K2RT");
                                insertStmt.setString(2, "Vroom");
                                insertStmt.setInt(3, 2015);
                                insertStmt.setInt(4, 151040);
                                insertStmt.executeUpdate();

                                insertStmt.setString(1, "712FD5");
                                insertStmt.setString(2, "Zoom");
                                insertStmt.setInt(3, 2012);
                                insertStmt.setInt(4, 96023);
                                insertStmt.executeUpdate();

                                insertStmt.setString(1, "945SDG");
                                insertStmt.setString(2, "Bzzu");
                                insertStmt.setInt(3, 2020);
                                insertStmt.setInt(4, 41050);
                                insertStmt.executeUpdate();

                                insertStmt.setString(1, "153SGH");
                                insertStmt.setString(2, "Cheet");
                                insertStmt.setInt(3, 2025);
                                insertStmt.setInt(4, 5120);
                                insertStmt.executeUpdate();

                                insertStmt.setString(1, "78F5RS");
                                insertStmt.setString(2, "Cheet");
                                insertStmt.setInt(3, 2025);
                                insertStmt.setInt(4, 9781);
                                insertStmt.executeUpdate();
                            }
                        } catch (SQLException e) {
                            System.err.println("Problém s databází.");
                        }
                        break;
                    case 3:
                        System.out.println("3");

                        try (Connection conn = DriverManager.getConnection(url, username, password)) {
                            System.out.println("Připojení k databázi bylo úspěšné!");
                            String příkazINSERT = "INSERT INTO auta (spz, model, rok_vyroby, najeto, barva) VALUES (?, ?, ?, ?, ?)";
                            try (PreparedStatement insertStmt = conn.prepareStatement(příkazINSERT)) {

                                insertStmt.setString(1, "6S58E7");
                                insertStmt.setString(2, "Rer");
                                insertStmt.setInt(3, 1999);
                                insertStmt.setInt(4, 2899899);
                                insertStmt.setString(5, "zelena");
                                insertStmt.executeUpdate();

                                insertStmt.setString(1, "58K2RT");
                                insertStmt.setString(2, "Vroom");
                                insertStmt.setInt(3, 2015);
                                insertStmt.setInt(4, 151040);
                                insertStmt.setString(5, "cerna");
                                insertStmt.executeUpdate();

                                insertStmt.setString(1, "712FD5");
                                insertStmt.setString(2, "Zoom");
                                insertStmt.setInt(3, 2012);
                                insertStmt.setInt(4, 96023);
                                insertStmt.setString(5, "oranzova");
                                insertStmt.executeUpdate();

                                insertStmt.setString(1, "945SDG");
                                insertStmt.setString(2, "Bzzu");
                                insertStmt.setInt(3, 2020);
                                insertStmt.setInt(4, 41050);
                                insertStmt.setString(5, "stribrna");
                                insertStmt.executeUpdate();

                                insertStmt.setString(1, "153SGH");
                                insertStmt.setString(2, "Cheet");
                                insertStmt.setInt(3, 2025);
                                insertStmt.setInt(4, 5120);
                                insertStmt.setString(5, "bila");
                                insertStmt.executeUpdate();

                                insertStmt.setString(1, "78F5RS");
                                insertStmt.setString(2, "Cheet");
                                insertStmt.setInt(3, 2025);
                                insertStmt.setInt(4, 9781);
                                insertStmt.setString(5, "cervena");
                                insertStmt.executeUpdate();
                            }
                        } catch (SQLException e) {
                            System.err.println("Problém s databází.");
                        }

                        break;
                    default:
                        break;
                }


                break;
            case 3:
                System.out.println("3");

                System.out.println("1 -> Vyhledání základní");
                System.out.println("2 -> Vyhledání s barvami");

                int choice3 = sc.nextInt();
                sc.nextLine();

                switch(choice3) {
                    case 1:
                        System.out.println("1");

                        System.out.println("Zadejte SPZ auta (nebo stiskněte ENTER pro přeskočení)");
                        String spz = sc.nextLine();
                        System.out.println("Zadejte model auta (nebo stiskněte ENTER pro přeskočení)");
                        String model = sc.nextLine();
                        System.out.println("Zadejte rok výroby (nebo zadejte 0 pro přeskočení)");
                        int rok = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Zadejte počet najetých km2 (nebo zadejte 0 pro přeskočení)");
                        int km = sc.nextInt();
                        sc.nextLine();

                        try (Connection connection = DriverManager.getConnection(url, username, password)){
                            String dotazSELECT = "SELECT * FROM auta;";
                            try (PreparedStatement statement = connection.prepareStatement(dotazSELECT)){
                                ResultSet resultSet = statement.executeQuery();
                                System.out.println("Seznam vhodných aut:");
                                while (resultSet.next()) {
                                    String spzAuto = resultSet.getString("spz");
                                    String modelAuto = resultSet.getString("model");
                                    int rokVydani = resultSet.getInt("rok_vyroby");
                                    int kmNajeto = resultSet.getInt("najeto");

                                    if ((spz.equals(spzAuto) || spz.isEmpty()) && (model.equals(modelAuto) || model.isEmpty()) && (rok == 0 || rok == rokVydani) && (km == 0 || km <= kmNajeto)){
                                        System.out.println(spzAuto + " " + modelAuto + " " + rokVydani + " " + kmNajeto);
                                    }
                                }
                            }
                            catch (SQLException e) {
                                System.err.println("Problém s SQL: " + e.getMessage());
                            }


                        }
                        catch (SQLException e){
                            System.err.println("Problém s SQL: " + e.getMessage());
                        }

                        break;
                    case 2:
                        System.out.println("2");

                        System.out.println("Zadejte SPZ auta (nebo stiskněte ENTER pro přeskočení)");
                        String spz2 = sc.nextLine();
                        System.out.println("Zadejte model auta (nebo stiskněte ENTER pro přeskočení)");
                        String model2 = sc.nextLine();
                        System.out.println("Zadejte rok výroby (nebo zadejte 0 pro přeskočení)");
                        int rok2 = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Zadejte počet najetých km2 (nebo zadejte 0 pro přeskočení)");
                        int km2 = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Zadejte barvu (nebo stiskněte ENTER pro přeskočení)");
                        String barva = sc.nextLine();

                        try (Connection connection = DriverManager.getConnection(url, username, password)){
                            String dotazSELECT = "SELECT * FROM auta;";
                            try (PreparedStatement statement = connection.prepareStatement(dotazSELECT)){
                                ResultSet resultSet = statement.executeQuery();
                                System.out.println("Seznam vhodných aut:");
                                while (resultSet.next()) {
                                    String spzAuto = resultSet.getString("spz");
                                    String modelAuto = resultSet.getString("model");
                                    int rokVydani = resultSet.getInt("rok_vyroby");
                                    int kmNajeto = resultSet.getInt("najeto");
                                    String barvaAuto = resultSet.getString("barva");

                                    if ((spz2.equals(spzAuto) || spz2.isEmpty()) && (model2.equals(modelAuto) || model2.isEmpty()) && (rok2 == 0 || rok2 == rokVydani) && (km2 == 0 || km2 <= kmNajeto) && (barva.equals(barvaAuto) || barva.isEmpty()) ){
                                        System.out.println(spzAuto + " " + modelAuto + " " + rokVydani + " " + kmNajeto + " " + barvaAuto);
                                    }
                                }
                            }
                            catch (SQLException e) {
                                System.err.println("Problém s SQL: " + e.getMessage());
                            }


                        }
                        catch (SQLException e){
                            System.err.println("Problém s SQL: " + e.getMessage());
                        }

                        break;
                }

                break;
            case 4:
                System.out.println("4");

                try (Connection conn = DriverManager.getConnection(url, username, password);
                     Statement stmt = conn.createStatement()) {
                    System.out.println("Připojení k databázi bylo úspěšné!");

                    String alterTableSQL = "ALTER TABLE auta ALTER COLUMN rok_vyroby VARCHAR(4)";
                    stmt.executeUpdate(alterTableSQL);
                    System.out.println("V tabulce 'auta' byl upraven sloupec 'rok_vyroby'.");
                } catch (SQLException e) {
                    System.err.println("Nastala chyba při práci s databází.");
                    e.printStackTrace();
                }

                break;
            case 5:
                System.out.println("5");

                try (Connection conn = DriverManager.getConnection(url, username, password);
                     Statement stmt = conn.createStatement()) {
                    System.out.println("Připojení k databázi bylo úspěšné!");

                    String dropTableSQL = "DROP TABLE IF EXISTS auta";
                    stmt.executeUpdate(dropTableSQL);
                    System.out.println("Tabulka 'auta' byla smazána.");
                } catch (SQLException e) {
                    System.err.println("Nastala chyba při práci s databází.");
                    e.printStackTrace();
                }

                break;
        }
    }


}
