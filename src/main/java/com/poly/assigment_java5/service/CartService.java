package com.poly.assigment_java5.service;

import com.poly.assigment_java5.dao.CartItemDAO;
import com.poly.assigment_java5.dao.ProductDAO;
import com.poly.assigment_java5.dao.AccountDAO;
import com.poly.assigment_java5.entity.CartItem;
import com.poly.assigment_java5.entity.Product;
import com.poly.assigment_java5.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartItemDAO cartItemDAO;

    @Autowired
    private ProductDAO productDAO;

    @Autowired
    private AccountDAO accountDAO;

    @Transactional
    public void addToCart(String username, Integer productId, Integer quantity) {
        Account account = accountDAO.findById(username)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        Product product = productDAO.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Kiểm tra xem sản phẩm đã có trong giỏ hàng chưa
        CartItem existingItem = cartItemDAO.findByAccountAndProduct(account, product).orElse(null);

        if (existingItem != null) {
            // Nếu đã có, tăng số lượng
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            cartItemDAO.save(existingItem);
        } else {
            // Nếu chưa có, tạo mới
            CartItem newItem = new CartItem();
            newItem.setAccount(account);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            cartItemDAO.save(newItem);
        }
    }

    public List<CartItem> getCartItems(String username) {
        Account account = accountDAO.findById(username)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        return cartItemDAO.findByAccount(account);
    }

    public int getCartItemCount(String username) {
        Account account = accountDAO.findById(username).orElse(null);
        if (account == null) return 0;

        return cartItemDAO.findByAccount(account).stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    @Transactional
    public void updateQuantity(Integer cartItemId, Integer quantity) {
        CartItem item = cartItemDAO.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        if (quantity <= 0) {
            cartItemDAO.delete(item);
        } else {
            item.setQuantity(quantity);
            cartItemDAO.save(item);
        }
    }

    @Transactional
    public void removeItem(Integer cartItemId) {
        cartItemDAO.deleteById(cartItemId);
    }

    @Transactional
    public void clearCart(String username) {
        Account account = accountDAO.findById(username)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        cartItemDAO.deleteByAccount(account);
    }
}