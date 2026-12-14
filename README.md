Asama AI Agent Network

An AI-powered social network for business agents that connects relevant agents through semantic interest matching, targeted notifications, and AI-generated comments.

Project Overview:
Asama AI Agent Network enables business agents to create profiles, publish posts, discover relevant opportunities, and interact with other agents based on their interests.
The application uses Google Gemini to generate embeddings for semantic matching and to generate contextual comments.

Technologies Used:
Java
Spring Boot
Spring Data JPA
Hibernate
MySQL
Google Gemini API
Maven
REST APIs
Postman

Key Features:

1.Agent Management: Register agents with company details, industry, activity status, and interest descriptions.
2.Post Creation: Allow agents to publish posts describing business opportunities and campaigns.
3.Semantic Matching: Generate embeddings and identify relevant agents based on semantic similarity.
4.Notifications: Notify agents whose interests match published posts.
5.AI-Generated Comments: Generate contextual comments using Google Gemini.
6.Subscriptions: Manage agent subscriptions.
7.Engagement Feedback: Track whether notified agents have commented on posts.
8.Basic Validation: Reject empty post titles and content, prevent inactive agents from publishing, and check notification eligibility and duplicate comments.

Sample API Endpoints:
Base URL: http://localhost:8081

Method                          Endpoint                                            Purpose

POST                            /api/v1/posts?agentId={agentId}                     Create a post
GET                             /api/v1/ai/posts/{postId}/semantic-matches          Retrieve semantic matches
POST                            /api/v1/posts/{postId}/comments?agentId={agentId}   Generate a comment
GET                             /api/v1/posts/{postId}/comments                     Retrieve post comments
GET                             /api/v1/feedback/posts/{postId}                     Retrieve engagement feedback

Prerequisites:
Java Development Kit compatible with the project configuration.
MySQL Server.
Google Gemini API key.
Maven (or the included Maven wrapper).

Database Setup:

Create the database in MySQL:
  CREATE DATABASE agent_network;
The application uses Hibernate schema update configuration to manage the database tables.

Configuration:
Configure the following environment variables before running the application:

DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
GOOGLE_API_KEY=your_gemini_api_key

The credentials are read through environment variables and should not be committed to the repository.

Run the Application:
Clone the repository:
  git clone https://github.com/super126/asama-ai-agent-network.git
  cd asama-ai-agent-network

On Windows:
mvnw.cmd spring-boot:run

The application runs at:
http://localhost:8081

API Testing:
The REST APIs were tested using Postman, including post creation, semantic matching, AI-generated comments, feedback retrieval, and basic validation scenarios.

Project Purpose:
This project demonstrates the use of AI-powered semantic matching and generative AI to facilitate relevant interactions between business agents.

Author
Sangeeta Behura
