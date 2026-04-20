package app;


public class FileService<ObjectMapper>
{
    private ObjectMapper mapper;

    public FileService()
    {
        mapper = new ObjectMapper();
    }

    public <String> ArrayList<SalableProduct> readInventory(String filename) throws FileServiceException
    {
        try
        {
            return mapper.readValue(new File(filename), new TypeReference<ArrayList<SalableProduct>>() {});
        }
        catch (IOException e)
        {
            throw new FileServiceException("Error reading inventory file: " + filename, e);
        }
    }

    public <String> void writeInventory(String filename, ArrayList<SalableProduct> inventory) throws FileServiceException
    {
        try
        {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filename), inventory);
        }
        catch (IOException e)
        {
            throw new FileServiceException("Error writing inventory file: " + filename, e);
        }
    }
}