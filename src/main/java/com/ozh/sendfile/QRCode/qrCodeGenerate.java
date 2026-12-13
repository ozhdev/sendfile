package com.ozh.sendfile.QRCode;

import org.jetbrains.annotations.NotNull;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import com.google.zxing.*;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.Buffer;
import java.util.HashMap;
import java.util.Map;

public class qrCodeGenerate {

    private String generateQRCodeContent;
    private int generateQRCodeWidth;
    private int generateQRCodeHeight;

    public qrCodeGenerate(@NotNull String _generateQRCodeContent ,
                          int _generateQRCodeWidth , int _generateQRCodeHeight)
    {
        generateQRCodeContent = _generateQRCodeContent;
        generateQRCodeHeight = _generateQRCodeHeight;
        generateQRCodeWidth = _generateQRCodeWidth;
    }

    public BufferedImage generateQRCodeBufferImage() throws WriterException {
        Map<EncodeHintType , Object> hints = new HashMap<>();
        hints.put(EncodeHintType.CHARACTER_SET , "UTF-8");
        hints.put(EncodeHintType.ERROR_CORRECTION , ErrorCorrectionLevel.H);
        hints.put(EncodeHintType.MARGIN , 1);

        BitMatrix matrix = new MultiFormatWriter().encode(
                this.generateQRCodeContent , BarcodeFormat.QR_CODE ,
                this.generateQRCodeWidth ,  this.generateQRCodeHeight ,
                hints
        );
        
        return MatrixToImageWriter.toBufferedImage(matrix);
    }

    public byte[] generatePNGBytes() throws WriterException , IOException {
        BufferedImage bufferedImage = generateQRCodeBufferImage();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(bufferedImage , "PNG" , baos);
        return baos.toByteArray();
    }
}
