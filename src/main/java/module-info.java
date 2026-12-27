module com.ozh.sendfile {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.ozh.sendfile to javafx.fxml;
    requires org.slf4j;
    requires ch.qos.logback.classic;
    requires okhttp3;
    requires ch.qos.logback.core;
    requires annotations;
    requires java.desktop;
    requires com.google.zxing;
    requires javafx.swing;  
    requires com.google.zxing.javase;
    requires jdk.httpserver;
    exports com.ozh.sendfile;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;
    requires kotlin.stdlib;
    requires com.fasterxml.jackson.datatype.jsr310;
    requires java.xml;
    requires java.sql;
    opens com.ozh.sendfile.QRCode to javafx.fxml;
    exports com.ozh.sendfile.Controller;
    opens com.ozh.sendfile.Controller to javafx.fxml;
    exports com.ozh.sendfile.Application;
    opens com.ozh.sendfile.Application to javafx.fxml;
    opens com.ozh.sendfile.UI to javafx.fxml;
    opens com.ozh.sendfile.Model to com.fasterxml.jackson.databind;
    opens com.ozh.sendfile.images.logo_ico.svg_ico;
}