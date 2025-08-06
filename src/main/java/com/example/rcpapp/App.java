package com.example.rcpapp;

import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.*;
import org.eclipse.swt.widgets.Menu;
import org.eclipse.swt.widgets.MenuItem;

public class App {
    private static int count = 0;

    public static void main(String[] args) {
        Display display = new Display();
        Shell shell = new Shell(display);
        shell.setText("Tabbed Form Application");
        shell.setSize(500, 350);
        shell.setLayout(new GridLayout());

        // Menu bar
        Menu menuBar = new Menu(shell, SWT.BAR);
        shell.setMenuBar(menuBar);

        MenuItem fileMenuItem = new MenuItem(menuBar, SWT.CASCADE);
        fileMenuItem.setText("File");
        Menu fileMenu = new Menu(shell, SWT.DROP_DOWN);
        fileMenuItem.setMenu(fileMenu);

        MenuItem exitItem = new MenuItem(fileMenu, SWT.PUSH);
        exitItem.setText("Exit");
        exitItem.addListener(SWT.Selection, e -> shell.close());

        MenuItem helpMenuItem = new MenuItem(menuBar, SWT.CASCADE);
        helpMenuItem.setText("Help");
        Menu helpMenu = new Menu(shell, SWT.DROP_DOWN);
        helpMenuItem.setMenu(helpMenu);

        MenuItem aboutItem = new MenuItem(helpMenu, SWT.PUSH);
        aboutItem.setText("About");
        aboutItem.addListener(SWT.Selection, e -> {
            new AboutDialog(shell, "About", "Count‑Up Application\nVersion 1.0").open();
        });

        // Tab folder
        TabFolder tabs = new TabFolder(shell, SWT.BORDER);
        tabs.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));

        // Counter tab
        TabItem tab1 = new TabItem(tabs, SWT.NONE);
        tab1.setText("Counter");
        Composite comp1 = new Composite(tabs, SWT.NONE);
        comp1.setLayout(new GridLayout(2, false));
        Label lbl = new Label(comp1, SWT.NONE);
        lbl.setText("Count: 0");
        Button btn = new Button(comp1, SWT.PUSH);
        btn.setText("UP");
        btn.addListener(SWT.Selection, ev -> {
            count++;
            System.out.println("Clicked...");
            lbl.setText("Count: " + count);
            comp1.layout();
        });
        tab1.setControl(comp1);

        // Form tab
        TabItem tab2 = new TabItem(tabs, SWT.NONE);
        tab2.setText("Form");
        Composite comp2 = new Composite(tabs, SWT.NONE);
        comp2.setLayout(new GridLayout(2, false));
        new Label(comp2, SWT.NONE).setText("Name:");
        Text name = new Text(comp2, SWT.BORDER);
        name.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
        new Label(comp2, SWT.NONE).setText("Email:");
        Text email = new Text(comp2, SWT.BORDER);
        email.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
        Button submit = new Button(comp2, SWT.PUSH);
        submit.setText("Submit");
        submit.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER, false, false, 2, 1));
        submit.addListener(SWT.Selection, ev -> {
            System.out.println("Submitted: " + name.getText() + " / " + email.getText());
        });
        tab2.setControl(comp2);

        shell.open();
        while (!shell.isDisposed()) {
            if (!display.readAndDispatch()) display.sleep();
        }
        display.dispose();
    }
}
