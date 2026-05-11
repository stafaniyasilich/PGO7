/**
 * Interface for objects that can provide a summary line of their state.
 */
public interface SummaryPrintable {
    /**
     * Builds a single string representing the summary of the shipment.
     * @return A formatted summary string.
     */
    String buildSummaryLine();
}