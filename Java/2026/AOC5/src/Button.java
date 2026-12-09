enum Op {
    APPEND, MUL, DIV, REPLACE, OCT, BKSP
}

public record Button(Op op, long numVal, String from, String to) {

    public static Button parse(String token) {
        if (token.equals("oct")) {
            return new Button(Op.OCT, 0L, null, null);
        } else if (token.equals("bksp")) {
            return new Button(Op.BKSP, 0L, null, null);
        } else if (token.startsWith("*")) {
            long val = Long.parseLong(token.substring(1));
            return new Button(Op.MUL, val, null, null);
        } else if (token.startsWith("/")) {
            long val = Long.parseLong(token.substring(1));
            return new Button(Op.DIV, val, null, null);
        } else if (token.contains("->")) {
            String[] parts = token.split("->");
            return new Button(Op.REPLACE, 0L, parts[0], parts[1]);
        } else {
            return new Button(Op.APPEND, 0L, token, null);
        }
    }

    public long apply(long x, boolean capAtFourDigits) {
        long next = switch (op) {
            case APPEND -> {
                String combined = (String.valueOf(x) + from).replaceFirst("^0+(?!$)", "");
                yield (capAtFourDigits && combined.length() > 4) ? x : Long.parseLong(combined);
            }
            case MUL -> {
                if (capAtFourDigits && x > 0 && numVal > 9999L / x) {
                    yield x;
                }
                yield numVal * x;
            }
            case DIV -> x / numVal;
            case REPLACE -> {
                String replaced = String.valueOf(x).replace(from, to).replaceFirst("^0+(?!$)", "");
                yield (capAtFourDigits && replaced.length() > 4) ? x : Long.parseLong(replaced);
            }
            case OCT -> Long.parseLong(Long.toOctalString(x));
            case BKSP -> x / 10;
        };

        return (capAtFourDigits && next > 9999L) ? x : next;
    }

    public String format() {
        return switch (op) {
            case APPEND  -> "[" + from + "]";
            case MUL     -> "[*" + numVal + "]";
            case DIV     -> "[/" + numVal + "]";
            case REPLACE -> "[" + from + "->" + to + "]";
            case OCT     -> "[oct]";
            case BKSP    -> "[bksp]";
        };
    }
}