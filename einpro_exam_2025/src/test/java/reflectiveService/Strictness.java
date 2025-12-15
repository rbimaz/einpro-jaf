package reflectiveService;

/// Defines the strictness levels for matching class names and method requirements.
///
/// - NONE: No strictness, any name is accepted (not recommended).
/// - THREE: Allows a maximum deviation of 3 characters in the class name.
/// - ONE: Allows a maximum deviation of 1 character in the class name.
/// - CASELESS: Class name must match but is not case-sensitive. Will be treated as EXACT if something besides Strings are compared.
/// - EXACT: Class name must match exactly.
///
public enum Strictness {
    NONE,
    THREE,
    ONE,
    CASELESS,
    EXACT;

    public int toInt() {
        int val;
        switch (this) {
            case NONE:
                val = Integer.MAX_VALUE;
                break;
            case THREE:
                val = 3;
                break;
            case ONE:
                val = 1;
                break;
            case CASELESS:
                val = 0;
                break;
            case EXACT:
                val = -1; // intended redundancy for clarity
                break;
            default:
                val = -1;
                break;
        };
        return val;
    }
}
