class DatabaseLayer {
    public String fetchData(int id) throws Exception {
        if (id <= 0) {
            throw new Exception("SQL Error: Invalid ID " + id);
        }
        return "данные_" + id;
    }
}
