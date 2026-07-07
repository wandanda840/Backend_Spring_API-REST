package tpspring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Service;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Service
public class UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
	private UserDetailsManager userDetailsManager;

    @Autowired
	private HttpServletRequest request;



    // Equivalent du POST pour ajouter un nouvel utilisateur
    public void newAccount(final String login, final String pwd) {
		if(userDetailsManager.userExists(login)) {
			throw new IllegalArgumentException("Not possible");
		}

		final UserDetails user = new User(login, passwordEncoder.encode(pwd), List.of(new SimpleGrantedAuthority("ROLE_USER")));
		userDetailsManager.createUser(user);
	}

    public boolean login(final String login, final String pwd) throws ServletException {
		final HttpSession session = request.getSession(false);

		if(session == null) {
			request.getSession(true);
			request.login(login, pwd);
			return true;
		}
		return false;
	}

}
