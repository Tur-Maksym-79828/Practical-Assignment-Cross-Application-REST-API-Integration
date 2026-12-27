package com.mtrxxp.gadgethub;

import java.util.List;

/** Supplier products together with the state of the supplier's API. */
public record ExternalProducts(String supplier, boolean available, String message, List<ExternalProduct> products) {
}
