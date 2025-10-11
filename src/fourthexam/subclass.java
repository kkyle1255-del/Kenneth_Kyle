/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fourthexam;

/**
 *
 * @author Admin
 */
public class subclass {
    
    class friendNodes {
        int userID;
        friendNodes prev;
        friendNodes next;
        
        public friendNodes(int userID) {
            this.userID = userID;
            this.prev = null;
            this.next = null;
        }
    }
    private class friendships {
        private friendNodes head = null;
        private friendNodes tail = null;
        
        public void addUser(int userID) {
            friendNodes friends = new friendNodes(userID);
            if (head == null) {
                head = tail = friends;
            }
            else {
                tail.next = friends;
                friends.prev = tail;
                tail = friends;
            }
        }
    
    public boolean get(int userID) {
        friendNodes current = head;
        while (current != null) {
            if (current.userID == userID) {
                return true;
            }
            current = current.next;
        }
        return false;
        }
    }
    
    private friendships[] users;
    
    
    
    public subclass(int numUsers) {
        users = new friendships[numUsers];
        for (int i = 0; i < numUsers; i++) {
            users[i] = new friendships();
        }
    }
    
    public void addFriendship(int userID1, int userID2) {
        users[userID1 - 1].addUser(userID2);
        users[userID2 - 1].addUser(userID1);
    }
    
    public friendships getRecommendation(int userID) {
        friendships recommend = new friendships();
        friendships directFriends = users[userID - 1];
        friendNodes friends = directFriends.head;
        
        while (friends != null) {
            friendships friendssaakongcrush = users[friends.userID - 1];
            friendNodes friendsnicrush = friendssaakongcrush.head;
            
            while (friendsnicrush != null) {
                int mgafriendsnicrush = friendsnicrush.userID;
                if (mgafriendsnicrush != userID && !directFriends.get(mgafriendsnicrush) && !recommend.get(mgafriendsnicrush)) {
                    recommend.addUser(mgafriendsnicrush);
                }
                friendsnicrush = friendsnicrush.next;
            }
            friends = friends.next;
        }
        return recommend;
    }
    
    public void printRecommend(int userID) {
        friendships recommend = getRecommendation(userID);
        System.out.println("Friend recommendations for " + userID + ": ");
        friendNodes current = recommend.head;
        while (current != null) {
            System.out.println(current.userID + " ");
            current = current.next;
        }
        System.out.println();
    }
}
