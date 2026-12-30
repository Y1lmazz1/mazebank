package com.example.mazebank.Models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.time.LocalDate;

public class DatebaseDriver {
    private Connection conn;

    public DatebaseDriver() {
        try {
            this.conn = DriverManager.getConnection("jdbc:sqlite:mazebank.db");
            createTablesAndMigrate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void createTablesAndMigrate() throws SQLException {
        String clientsSql = "CREATE TABLE IF NOT EXISTS Clients (" +
                "fName TEXT," +
                "lName TEXT," +
                "payeeAddress TEXT UNIQUE," +
                "checkingAccount TEXT," +
                "checkingBalance REAL DEFAULT 0," +
                "checkingLimit INTEGER DEFAULT 10," +
                "savingAccount TEXT," +
                "savingBalance REAL DEFAULT 0," +
                "savingLimit REAL DEFAULT 2000," +
                "date TEXT," +
                "password TEXT" +
                ");";

        String transactionsSql = "CREATE TABLE IF NOT EXISTS Transactions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "sender TEXT," +
                "receiver TEXT," +
                "amount REAL," +
                "date TEXT," +
                "message TEXT" +
                ");";

        String adminsSql = "CREATE TABLE IF NOT EXISTS Admins (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT UNIQUE," +
                "password TEXT" +
                ");";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(clientsSql);
            stmt.execute(transactionsSql);
            stmt.execute(adminsSql);
        }

        addColumnIfMissing("Clients", "checkingBalance", "REAL DEFAULT 0");
        addColumnIfMissing("Clients", "checkingLimit", "INTEGER DEFAULT 10");
        addColumnIfMissing("Clients", "savingBalance", "REAL DEFAULT 0");
        addColumnIfMissing("Clients", "savingLimit", "REAL DEFAULT 2000");

        seedInitialData();
    }

    private void addColumnIfMissing(String table, String column, String definition) {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("ALTER TABLE " + table + " ADD COLUMN " + column + " " + definition + ";");
        } catch (SQLException ignored) {
            // Column already exists
        }
    }

    private void seedInitialData() {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("INSERT OR IGNORE INTO Admins (username, password) VALUES ('admin', 'admin');");
            try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM Clients")) {
                if (rs.next() && rs.getInt(1) == 0) {
                    addClient("Ahmet", "Yilmaz", "ahmet@example.com", "3201 4455", 3500.0, "3201 8899", 5000.0, LocalDate.now().toString(), "1234pass");
                }
            }
            try (Statement upd = conn.createStatement()) {
                upd.execute("UPDATE Clients SET checkingBalance = 3500.0, savingBalance = 5000.0 WHERE payeeAddress = 'ahmet@example.com' AND (checkingBalance IS NULL OR checkingBalance = 0) AND (savingBalance IS NULL OR savingBalance = 0);");
            }
            try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM Transactions")) {
                if (rs.next() && rs.getInt(1) == 0) {
                    insertTransaction("MazeBank", "ahmet@example.com", 1500.0, LocalDate.now().minusDays(2).toString(), "Hos geldin bonusu");
                    insertTransaction("ahmet@example.com", "kira@evsahibi.com", 650.0, LocalDate.now().minusDays(1).toString(), "Aylik kira odemesi");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean addClient(String fName, String lName, String payeeAddress,
                             String checkingAccount, String savingAccount,
                             String date, String password) {
        return addClient(fName, lName, payeeAddress, checkingAccount, 0.0, savingAccount, 0.0, date, password);
    }

    public boolean addClient(String fName, String lName, String payeeAddress,
                             String checkingAccount, double checkingBalance,
                             String savingAccount, double savingBalance,
                             String date, String password) {
        String sql = "INSERT INTO Clients (fName, lName, payeeAddress, checkingAccount, checkingBalance, checkingLimit, savingAccount, savingBalance, savingLimit, date, password) " +
                "VALUES (?, ?, ?, ?, ?, 10, ?, ?, 2000, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, fName);
            pstmt.setString(2, lName);
            pstmt.setString(3, payeeAddress);
            pstmt.setString(4, checkingAccount);
            pstmt.setDouble(5, checkingBalance);
            pstmt.setString(6, savingAccount);
            pstmt.setDouble(7, savingBalance);
            pstmt.setString(8, date);
            pstmt.setString(9, password);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error adding client: " + e.getMessage());
            return false;
        }
    }

    public boolean isClientValid(String payeeAddress, String password) {
        String sql = "SELECT 1 FROM Clients WHERE payeeAddress = ? AND password = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, payeeAddress);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean isAdminValid(String username, String password) {
        String sql = "SELECT 1 FROM Admins WHERE username = ? AND password = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            return false;
        }
    }

    public Client getClientObject(String payeeAddress, String password) {
        String sql = "SELECT * FROM Clients WHERE payeeAddress = ? AND password = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, payeeAddress);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToClient(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public ResultSet getClientData(String payeeAddress, String password) {
        try {
            String sql = "SELECT * FROM Clients WHERE payeeAddress = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, payeeAddress);
            pstmt.setString(2, password);
            return pstmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public ObservableList<Client> getAllClients() {
        ObservableList<Client> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM Clients ORDER BY rowid DESC";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRowToClient(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public ObservableList<Client> searchClients(String query) {
        ObservableList<Client> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM Clients WHERE payeeAddress LIKE ? OR fName LIKE ? OR lName LIKE ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String pattern = "%" + query + "%";
            pstmt.setString(1, pattern);
            pstmt.setString(2, pattern);
            pstmt.setString(3, pattern);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToClient(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean deleteClient(String payeeAddress) {
        String sql = "DELETE FROM Clients WHERE payeeAddress = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, payeeAddress);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean depositSavings(String payeeAddress, double amount) {
        if (amount <= 0) return false;
        String sql = "UPDATE Clients SET savingBalance = COALESCE(savingBalance, 0) + ? WHERE payeeAddress = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, amount);
            pstmt.setString(2, payeeAddress);
            int updated = pstmt.executeUpdate();
            if (updated > 0) {
                insertTransaction("MazeBank Admin", payeeAddress, amount, LocalDate.now().toString(), "Admin para yatirma");
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean transferBetweenAccounts(String payeeAddress, boolean fromCheckingToSavings, double amount) {
        if (amount <= 0) return false;
        String selectSql = "SELECT checkingBalance, savingBalance FROM Clients WHERE payeeAddress = ?";
        try (PreparedStatement selectStmt = conn.prepareStatement(selectSql)) {
            selectStmt.setString(1, payeeAddress);
            try (ResultSet rs = selectStmt.executeQuery()) {
                if (!rs.next()) return false;
                double chBal = rs.getDouble("checkingBalance");
                double svBal = rs.getDouble("savingBalance");
                if (fromCheckingToSavings && chBal < amount) return false;
                if (!fromCheckingToSavings && svBal < amount) return false;

                double newCh = fromCheckingToSavings ? chBal - amount : chBal + amount;
                double newSv = fromCheckingToSavings ? svBal + amount : svBal - amount;

                String updateSql = "UPDATE Clients SET checkingBalance = ?, savingBalance = ? WHERE payeeAddress = ?";
                try (PreparedStatement upd = conn.prepareStatement(updateSql)) {
                    upd.setDouble(1, newCh);
                    upd.setDouble(2, newSv);
                    upd.setString(3, payeeAddress);
                    return upd.executeUpdate() > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean sendMoney(String senderAddress, String receiverAddress, double amount, String message) {
        if (amount <= 0 || senderAddress == null || receiverAddress == null || receiverAddress.isBlank()) {
            return false;
        }
        try {
            conn.setAutoCommit(false);
            double senderBal;
            try (PreparedStatement check = conn.prepareStatement("SELECT checkingBalance FROM Clients WHERE payeeAddress = ?")) {
                check.setString(1, senderAddress);
                try (ResultSet rs = check.executeQuery()) {
                    if (!rs.next()) {
                        conn.rollback();
                        return false;
                    }
                    senderBal = rs.getDouble("checkingBalance");
                    if (senderBal < amount) {
                        conn.rollback();
                        return false;
                    }
                }
            }
            try (PreparedStatement deduct = conn.prepareStatement("UPDATE Clients SET checkingBalance = checkingBalance - ? WHERE payeeAddress = ?")) {
                deduct.setDouble(1, amount);
                deduct.setString(2, senderAddress);
                deduct.executeUpdate();
            }
            try (PreparedStatement credit = conn.prepareStatement("UPDATE Clients SET checkingBalance = checkingBalance + ? WHERE payeeAddress = ?")) {
                credit.setDouble(1, amount);
                credit.setString(2, receiverAddress);
                credit.executeUpdate();
            }
            insertTransaction(senderAddress, receiverAddress, amount, LocalDate.now().toString(), message == null ? "" : message);
            conn.commit();
            return true;
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ignored) {}
            e.printStackTrace();
            return false;
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException ignored) {}
        }
    }

    public boolean updatePassword(String payeeAddress, String newPassword) {
        if (newPassword == null || newPassword.isBlank()) return false;
        String sql = "UPDATE Clients SET password = ? WHERE payeeAddress = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newPassword);
            pstmt.setString(2, payeeAddress);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ObservableList<Transaction> getTransactions(String payeeAddress) {
        ObservableList<Transaction> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM Transactions WHERE sender = ? OR receiver = ? ORDER BY id DESC";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, payeeAddress);
            pstmt.setString(2, payeeAddress);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String dateStr = rs.getString("date");
                    LocalDate date = LocalDate.now();
                    if (dateStr != null && !dateStr.isBlank()) {
                        try {
                            date = LocalDate.parse(dateStr);
                        } catch (Exception ignored) {}
                    }
                    list.add(new Transaction(
                            rs.getString("sender"),
                            rs.getString("receiver"),
                            rs.getDouble("amount"),
                            date,
                            rs.getString("message")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private void insertTransaction(String sender, String receiver, double amount, String date, String message) throws SQLException {
        String sql = "INSERT INTO Transactions (sender, receiver, amount, date, message) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, sender);
            pstmt.setString(2, receiver);
            pstmt.setDouble(3, amount);
            pstmt.setString(4, date);
            pstmt.setString(5, message);
            pstmt.executeUpdate();
        }
    }

    private Client mapRowToClient(ResultSet rs) throws SQLException {
        String fName = rs.getString("fName");
        String lName = rs.getString("lName");
        String payeeAddress = rs.getString("payeeAddress");
        String chNum = rs.getString("checkingAccount");
        double chBal = rs.getDouble("checkingBalance");
        int chLimit = rs.getInt("checkingLimit");
        String svNum = rs.getString("savingAccount");
        double svBal = rs.getDouble("savingBalance");
        double svLimit = rs.getDouble("savingLimit");
        String dateStr = rs.getString("date");
        LocalDate date = LocalDate.now();
        if (dateStr != null && !dateStr.isBlank()) {
            try {
                date = LocalDate.parse(dateStr);
            } catch (Exception ignored) {}
        }
        ChekingAccount chAcc = new ChekingAccount(payeeAddress, chNum != null ? chNum : "N/A", chBal, chLimit > 0 ? chLimit : 10);
        SavingsAccount svAcc = new SavingsAccount(payeeAddress, svNum != null ? svNum : "N/A", svBal, svLimit > 0 ? svLimit : 2000);
        return new Client(fName, lName, payeeAddress, chAcc, svAcc, date);
    }

    public void close() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing DB connection: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        DatebaseDriver db = new DatebaseDriver();
        boolean added = db.addClient("Ahmet", "Yılmaz", "ahmet@example.com",
                "TR123", "TR456", "2025-06-10", "1234pass");
        System.out.println("Added client: " + added);
        boolean valid = db.isClientValid("ahmet@example.com", "1234pass");
        System.out.println("Client valid? " + valid);
        db.close();
    }
}
