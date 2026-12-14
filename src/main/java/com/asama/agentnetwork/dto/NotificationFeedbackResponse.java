package com.asama.agentnetwork.dto;

public class NotificationFeedbackResponse {
	private Long notificationId;
    private Long postId;
    private Long agentId;
    private String agentName;
    private boolean commented;

    public NotificationFeedbackResponse(
            Long notificationId,
            Long postId,
            Long agentId,
            String agentName,
            boolean commented) {

        this.notificationId = notificationId;
        this.postId = postId;
        this.agentId = agentId;
        this.agentName = agentName;
        this.commented = commented;
    }

    public Long getNotificationId() {
        return notificationId;
    }

    public Long getPostId() {
        return postId;
    }

    public Long getAgentId() {
        return agentId;
    }

    public String getAgentName() {
        return agentName;
    }

    public boolean isCommented() {
        return commented;
    }
}
