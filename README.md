# OnlineStore

## Build from source

In IntelliJ IDEA open the project folder, select a JDK (11+), mark src as Sources Root and run Shop.main. In VS Code open the folder with Java support, open src/Shop.java and click Run above main. From a terminal in src run `javac Shop.java`, then `java Shop`. All classes use the default package. The bundled JAR is a snapshot. Run the source after making edits.

## Demo login

Customer: customer / 1234. Seller: seller / 1234. Enter the username first and the password second. These fixed, case-sensitive accounts are public classroom examples. Sign out between roles. Closing the app resets the store.

## Controls

Click a product button to select it for cart and seller edits. Add to cart increments, Set quantity replaces, Remove deletes the entire line. Set stock replaces the available count. Set price changes the whole-KD catalogue price, including open carts. Choose Card to simulate immediate payment or Cash on delivery to pay when the seller marks the order delivered. Place order processes the entire cart. Checkout fills Order ID with the latest receipt number. Enter an earlier ID to track or advance that order. Delivery collects pending cash automatically. Each account opens its own panel. In the seller panel click Sales report for totals across all orders. The report is independent of the selected product and order ID. Sign out to switch roles within the same session.
