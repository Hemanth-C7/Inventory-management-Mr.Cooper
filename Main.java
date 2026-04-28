import java.util.*;
class Product{
    private String sku;
    private String name;
    private int currentStock;
    private int reorderLevel;
    private int supplierId;

    public Product(String sku, String name, int currentStock, int reorderLevel, int supplierId){
        this.sku = sku;
        this.name = name;
        this.currentStock = currentStock;
        this.reorderLevel = reorderLevel;
        this.supplierId = supplierId;
    }

    public String getSku(){
        return sku;
    }
    public String getName(){
        return name;
    }
    public int getStock(){
        return currentStock;
    }
    public int getReorderLevel(){
        return reorderLevel;
    }
    public void setStock(int stock){
        this.currentStock = stock;
    }
}

class StockMovement{
    private int id;
    private String sku;
    private String type;
    private int quantity;

    public StockMovement(int id, String sku, String type, int qty) {
        this.id = id;
        this.sku = sku;
        this.type = type;
        this.quantity = qty;
    }

    public String getSku(){ 
        return sku; 
    }
    public String getType(){
        return type; 
    }
    public int getQuantity(){
        return quantity; 
    }
}



class InventoryService{
    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<StockMovement> movements = new ArrayList<>();
    private int movementId = 1;

    public void addProduct(String sku, String name, int stock, int reorder, int supplierId){
        products.add(new Product(sku, name, stock, reorder, supplierId));
        System.out.println("Products are added");
    }

    public void updateStock(String sku, String type, int qty){
        for (Product p : products) {
            if (p.getSku().equals(sku)) {

                int stock = p.getStock();

                switch (type) {
                    case "receipt":
                    case "return":
                        stock += qty;
                        System.out.println("No");
                        break;

                    case "sale":
                        if ((stock - qty)< 0) {
                            System.out.println("Invalid operation");
                            return;
                        }
                        else{
                            stock -= qty;
                            System.out.println("No");
                            break;
                        }
                    case "write_off":
                        if ((stock - qty) < 0) {
                            System.out.println("Invalid operation");
                            return;
                        }
                        else{
                            stock-=qty;
                            System.out.println("Yes");
                            break;
                        }

                    case "adjustment":
                        stock += qty;
                        System.out.println("Yes");
                        break;
                    case "transfer":
                        stock += qty;
                        System.out.println("No");
                        break;
                }
                p.setStock(stock);

                movements.add(new StockMovement(movementId++, sku, type, qty));

                System.out.println("Updated! Current stock: " + stock);
                return;
            }
        }
        System.out.println("Product not found");
    }

    public void isLowStock(String sku){
        for (Product p : products){
            if (p.getSku().equals(sku)){
                if (p.getStock() < p.getReorderLevel())
                    System.out.println("Low stock");
                else
                    System.out.println("Stock OK");
            }
        }
    }

    public void getStockHistory(String sku){
        for (StockMovement m : movements){
            if (m.getSku().equals(sku)){
                System.out.println(m.getType() + " = " + m.getQuantity());
            }
        }
    }

    public void getDashboard(){
        for (Product p : products){
            System.out.println(p.getSku() + " | " + p.getName() + " | Stock: " + p.getStock());
        }
    }


    public void createPO(int supplierId){
        System.out.println("PO created for supplier: " + supplierId);
    }
     
    //Delivery history
    public void getDeliveryHistory(){
        System.out.println("Delivery history shown");
    }

    public void approve(){
        System.out.println("PO Approved but supplier not responding");
    }

    public void send(){
        System.out.println("PO Sent");
    }

    public void receive(){
        System.out.println("Goods Received");
    }

    public void cancel(){
        System.out.println("PO Cancelled");
    }

    public void record(){
        System.out.println("GR Recorded");
    }

    public void flagDiscrepancy(){
        System.out.println("Discrepancy flagged");
    }

    public void close(){
        System.out.println("GR   Closed");
    }
    
    //audit log
    public void getAuditTrail(){
    for (StockMovement m : movements){
        System.out.println(m.getSku() + " | " + m.getType() + " | " + m.getQuantity());
        }
    }

    //give alerts
    public void getAlerts(){
    for (Product p : products){
        if (p.getStock() < p.getReorderLevel()){
            System.out.println("ALERT: " + p.getName() + " is low on stock!");
            }
        }
    }
}



public class Main{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        InventoryService service = new InventoryService();

        service.addProduct("P1", "Pen", 10, 5, 1);
        service.addProduct("P2", "Book", 20, 10, 1);

        while (true){
            System.out.println("\n1.Add 2.Update 3.LowStock 4.History 5.Dashboard 6.CreatePO 7.Approve 8.Send 9.Receive 10.Cancel 11.Record 12.FlagDiscrepancy 13.Close 14.AuditTrail 15.DeliveryHistory 16.Alerts 17.Exit");
            int ch = sc.nextInt();

            switch (ch){

                case 1:
                    sc.nextLine();
                    System.out.print("SKU: ");
                    String sku = sc.nextLine();

                    System.out.print("name: ");
                    String name = sc.nextLine();

                    System.out.print("stock: ");
                    int stock = sc.nextInt();

                    System.out.print("reorder: ");
                    int reorder = sc.nextInt();

                    System.out.print("supplierId: ");
                    int sid = sc.nextInt();

                    service.addProduct(sku, name, stock, reorder, sid);
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("SKU: ");
                    String s = sc.nextLine();

                    System.out.print("Type: ");
                    String type = sc.nextLine();

                    System.out.print("Qty: ");
                    int qty = sc.nextInt();

                    service.updateStock(s, type, qty);
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("SKU: ");
                    service.isLowStock(sc.nextLine());
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("SKU: ");
                    service.getStockHistory(sc.nextLine());
                    break;

                case 5:
                    service.getDashboard();
                    break;

                case 6:
                    System.out.print("Enter Supplier ID: ");
                    int supId = sc.nextInt();
                    service.createPO(supId);
                    break;

                case 7:
                    service.approve();
                    break;

                case 8:
                    service.send();
                    break;

                case 9:
                    service.receive();
                    break;

                case 10:
                    service.cancel();
                    break;

                case 11:
                    service.record();
                    break;

                case 12:
                    service.flagDiscrepancy();
                    break;

                case 13:
                    service.close();
                    break;

                case 14:
                    service.getAuditTrail();
                    break;

                case 15:
                    service.getDeliveryHistory();
                    break;

                case 16:
                    service.getAlerts();
                    break;

                case 17:
                    return;
            }
        }
    }
}