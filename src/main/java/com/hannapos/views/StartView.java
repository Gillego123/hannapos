package com.hannapos.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.security.AuthenticationContext;
import jakarta.annotation.security.PermitAll;
import org.springframework.security.core.userdetails.UserDetails;

@Route("")
@PageTitle("Hanna POS")
@PermitAll
public class StartView extends VerticalLayout {

    public StartView(AuthenticationContext authenticationContext) {
        addClassName("start-view");
        setSizeFull();
        setPadding(true);
        setSpacing(true);

        String username = authenticationContext
                .getAuthenticatedUser(UserDetails.class)
                .map(UserDetails::getUsername)
                .orElse("team member");

        Button signOut = new Button("Sign out", click -> authenticationContext.logout());
        HorizontalLayout header = new HorizontalLayout(new Span("HANNA POS"), signOut);
        header.addClassName("start-header");
        header.setWidthFull();
        header.setAlignItems(Alignment.CENTER);
        header.expand(header.getComponentAt(0));

        add(header, new H1("Your point of sale starts here"),
                new Paragraph("Welcome, " + username + ". You’re signed in."));
    }
}
