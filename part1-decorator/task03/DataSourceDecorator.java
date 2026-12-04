public abstract class DataSourceDecorator implements DataSource {
    protected final DataSource wrappee;

    public DataSourceDecorator(DataSource wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void writeData(String payload) {
        wrappee.writeData(payload);
    }

    @Override
    public String readData() {
        return wrappee.readData();
    }
}