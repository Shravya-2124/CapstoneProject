package com.smartpizza.serviceImpl;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.smartpizza.dto.CartItemDTO;
import com.smartpizza.entity.CartItem;
import com.smartpizza.repository.CartItemRepo;
import com.smartpizza.service.CartItemService;
 
@Service
public class CartItemServiceImpl implements CartItemService {
 
    @Autowired
    private CartItemRepo cartItemRepo;
 
    @Override
    public CartItem addCartItem(CartItemDTO cartItemDTO) {
 
        CartItem cartItem = new CartItem();
 
        cartItem.setQuantity(cartItemDTO.getQuantity());
        cartItem.setSubTotal(cartItemDTO.getSubTotal());
 
        return cartItemRepo.save(cartItem);
    }
 
    @Override
    public CartItem getCartItemById(Long id) {
 
        return cartItemRepo.findById(id).orElse(null);
    }
 
    @Override
    public List<CartItem> getAllCartItems() {
 
        return cartItemRepo.findAll();
    }
 
    @Override
    public void deleteCartItem(Long id) {
 
        cartItemRepo.deleteById(id);
    }
}