package ob01;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.nio.charset.StandardCharsets;

public class RSAjiaMi {
    // 核心配置参数
    private static final int BIT_LENGTH = 1024; // RSA密钥位数
    private static final int PREVIEW_LENGTH = 50; // 预览字符数
    private static final BigInteger PUBLIC_EXPONENT = BigInteger.valueOf(65537); // 常用公钥指数

    // RSA密钥组件
    private final BigInteger n;  // 模数
    private final BigInteger e;  // 公钥指数
    private final BigInteger d;  // 私钥指数

    public RSAjiaMi() {
        SecureRandom random = new SecureRandom();

        // 1. 生成两个大质数 (添加安全预览)
        BigInteger p = generatePrimeWithPreview("质数P", BIT_LENGTH, random);
        BigInteger q = generatePrimeWithPreview("质数Q", BIT_LENGTH, random);

        // 2. 计算模数 n = p * q
        this.n = p.multiply(q);
        System.out.println("模数n (预览): " + safePreview(n.toString(), PREVIEW_LENGTH));
        System.out.println("n的实际位数: " + n.bitLength() + " 位");

        // 3. 计算φ(n) = (p-1)*(q-1)
        BigInteger phi = p.subtract(BigInteger.ONE)
                .multiply(q.subtract(BigInteger.ONE));

        // 4. 设置公钥指数
        this.e = PUBLIC_EXPONENT;

        // 5. 计算私钥指数 d = e⁻¹ mod φ(n)
        this.d = e.modInverse(phi);
        System.out.println("私钥指数d已生成");
    }

    // 安全生成质数并显示预览
    private BigInteger generatePrimeWithPreview(String name, int bits, SecureRandom random) {
        long startTime = System.currentTimeMillis();
        BigInteger prime = BigInteger.probablePrime(bits, random);
        long duration = System.currentTimeMillis() - startTime;

        String preview = safePreview(prime.toString(), PREVIEW_LENGTH);
        System.out.printf("%s (生成耗时: %d ms):\n%s\n", name, duration, preview);
        System.out.printf("%s实际位数: %d 位 (十进制%d位)\n",
                name, prime.bitLength(), prime.toString().length());

        return prime;
    }

    // 安全字符串预览方法（核心修改点）
    private static String safePreview(String fullStr, int previewLength) {
        if (fullStr == null || fullStr.isEmpty()) {
            return "[空字符串]";
        }

        if (fullStr.length() <= previewLength) {
            return fullStr + " [总长度: " + fullStr.length() + "]";
        }

        return fullStr.substring(0, previewLength) +
                "... [总长度: " + fullStr.length() + "]";
    }

    // 将字符串转换为BigInteger
    private BigInteger stringToBigInteger(String text) {
        byte[] bytes = text.getBytes(StandardCharsets.UTF_8);

        // 处理空字符串特殊情况
        if (bytes.length == 0) {
            return BigInteger.ZERO;
        }

        return new BigInteger(1, bytes); // 1表示正数
    }

    // 加密
    public BigInteger encrypt(String message) {
        System.out.println("\n========= 加密过程 =========");
        System.out.println("原始消息: \"" + message + "\"");

        BigInteger msgAsInt = stringToBigInteger(message);
        System.out.println("转换为大整数: " + safePreview(msgAsInt.toString(), PREVIEW_LENGTH));

        BigInteger encrypted = msgAsInt.modPow(e, n);
        System.out.println("加密后: " + safePreview(encrypted.toString(), PREVIEW_LENGTH));

        return encrypted;
    }

    // 解密
    public String decrypt(BigInteger encrypted) {
        System.out.println("\n========= 解密过程 =========");
        System.out.println("接收到的加密数据: " + safePreview(encrypted.toString(), PREVIEW_LENGTH));

        BigInteger decrypted = encrypted.modPow(d, n);
        System.out.println("解密为数字: " + safePreview(decrypted.toString(), PREVIEW_LENGTH));

        // 转换回字符串
        byte[] decryptedBytes = decrypted.toByteArray();

        // 处理首位可能为0的特殊情况
        String recovered;
        if (decryptedBytes[0] == 0 && decryptedBytes.length > 1) {
            recovered = new String(decryptedBytes, 1, decryptedBytes.length - 1,
                    StandardCharsets.UTF_8);
        } else {
            recovered = new String(decryptedBytes, StandardCharsets.UTF_8);
        }

        System.out.println("解密后消息: \"" + recovered + "\"");
        return recovered;
    }

    public static String encryptionData(String data) {

        // 1. 初始化RSA系统
        RSAjiaMi rsa = new RSAjiaMi();

        // 2. 要加密的消息
//            System.out.println("请输入你的密码");
//            Scanner scanner = new Scanner(System.in);
//            String password = scanner.next();
        String originalMessage = data;

        // 3. 加密
        BigInteger encrypted = rsa.encrypt(originalMessage);

        // 4. 解密
        String decryptedMessage = rsa.decrypt(encrypted);

        // 5. 验证解密结果
        if (originalMessage.equals(decryptedMessage)) {
            System.out.println("\n===== 验证成功! 原始消息与解密消息相同 =====");
        } else {
            System.err.println("\n!!!!! 错误: 解密结果不匹配 !!!!!");
            System.out.println("原始长度: " + originalMessage.length());
            System.out.println("解密长度: " + decryptedMessage.length());
        }
        return decryptedMessage;
    }
}