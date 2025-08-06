package com.example.rcpapp;

import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Dialog;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;

/**
 * A custom dialog to display "About" info.
 */
public class AboutDialog extends Dialog {

    private String title;
    private String message;

    public AboutDialog(Shell parent, String title, String message) {
        super(parent, SWT.APPLICATION_MODAL | SWT.DIALOG_TRIM);
        this.title = title;
        this.message = message;
    }

    public void open() {
        Shell parent = getParent();
        Shell shell = new Shell(parent, getStyle());
        shell.setText(title);
        shell.setLayout(new GridLayout(1, false));

        Label lbl = new Label(shell, SWT.WRAP);
        lbl.setText(message);
        lbl.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));

        Button ok = new Button(shell, SWT.PUSH);
        ok.setText("OK");
        ok.setLayoutData(new GridData(SWT.CENTER, SWT.CENTER, true, false));
        ok.addListener(SWT.Selection, e -> shell.close());

        shell.pack();
        shell.open();

        Display display = parent.getDisplay();
        while (!shell.isDisposed()) {
            if (!display.readAndDispatch()) display.sleep();
        }
    }
}
