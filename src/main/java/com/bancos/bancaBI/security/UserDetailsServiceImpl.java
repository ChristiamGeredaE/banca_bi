package com.bancos.bancaBI.security;




import com.bancos.bancaBI.entity.Cliente;
import com.bancos.bancaBI.excepciones.CLIENTENOENCONTRADO;
import com.bancos.bancaBI.repository.clienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private clienteRepository ClienteRepository;

    @Override
    public UserDetails loadUserByUsername(String dpi) throws UsernameNotFoundException{
        Cliente cliente = ClienteRepository.findByDpiCliente(dpi)
                .orElseThrow(()-> new UsernameNotFoundException("Cliente no encontrado"));


        return  new User(
          cliente.getDpiCliente(),
                cliente.getPassword(),
                    List.of(new SimpleGrantedAuthority(cliente.getRole()))
        );



    }
}
