# OnlineStore slide guide

Page numbers refer to the PDF slides. The project methods are written for this store. The slides teach the Java features used inside them.

| Where to look | What to explain | Chapter and pages |
|---|---|---|
| Cart, Store and Order | Arrays hold quantities. ArrayList.add, size and get handle accepted orders. Arrays.equals compares password characters and Arrays.fill clears them. | 7, pp. 119, 127–130 |
| ShopPanel.row | A variable-length parameter accepts the controls for one row. | 7, p. 111 |
| Product and ShopPanel | Invalid values cause an IllegalArgumentException. The catch block uses getMessage to display the reason. | 8, pp. 10–15 |
| Store.signIn | equals compares the username with the expected text. | 9, p. 87 |
| LoginPanel and ShopPanel | instanceof identifies the customer role. | 10, pp. 61–65 |
| PaymentMethod, CardPayment and CashOnDelivery | An interface allows either payment object to answer process(). | 10, section on interfaces |
| Exit button | System.exit ends the session. | 11, p. 55 |
| Shop and LoginPanel | Window settings, action listeners and password input. | 12, pp. 52, 68–69 |
| ShopPanel | Integer.parseInt, fonts and the selected payment index. | 12, pp. 21, 100–103, 123 |
| LoginPanel.showPage | setVisible switches the visible panel. validate updates the layout and repaint refreshes the screen. | 12, pp. 173, 206, 213 |
| LoginPanel and ShopPanel | FlowLayout, BorderLayout, GridLayout, JPanel and read-only text areas in scroll panes. | 12, pp. 197, 204–206, 213–220, 223–224 |

## Demo checks

Sign out and return to the customer account. The cart and payment choice remain in the current session. Check the displayed payment choice before placing an order. Changing roles hides the old screen. Only the active screen can handle clicks.

An empty cart is detected with a boolean flag in Store.cartLines(). The active panel is checked by comparing object references in LoginPanel.isActivePanel().
