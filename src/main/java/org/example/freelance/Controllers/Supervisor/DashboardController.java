package org.example.freelance.Controllers.Supervisor;

import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.text.Text;

public class DashboardController {
    public Text gig_pending_approval_lbl;
    public Text deliverable_to_review_label;
    public Text active_gig_lbl;
    public Text total_approved_lbl;
    public ListView gigs_awaiting_approval_listview;
    public ListView deliverable_awaiting_review_listview;
    public Label approved_gigs_and_deliverable_reviewed_label;
    public Label average_review_time_lbl;
    public Label revision_rate_lbl;
}
