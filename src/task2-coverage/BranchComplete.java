public class BranchComplete {
    public enum Action {
        ABDUCT, PET, CRY, SMILE
    }

    /**
     * Helps alien decide on what to do.
     * @param responseToFriendshipRequest the response from an Earthling.
     */
    public static Action attemptToMakeFriend(String responseToFriendshipRequest) {
        // First identify the level of understanding of the earthling.
        if ("42".equals(responseToFriendshipRequest)) {
            // Clearly, they know something...
            return Action.ABDUCT;
        }

        // Otherwise act as normal
        if (responseToFriendshipRequest.equals("wolf")) {
            return Action.PET;
        } else if (responseToFriendshipRequest.equals("ok")) {
            return Action.SMILE;
        } else {
            return Action.CRY;
        }
    }
}

