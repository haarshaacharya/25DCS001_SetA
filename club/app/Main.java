package club.app;

import java.util.Locale;

import club.model.BasicMembership;
import club.model.FreezeLimitException;
import club.model.Freezable;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = {
                new BasicMembership("Asha", 3),
                new BasicMembership("Ravi"),
                new PremiumMembership("Meera", 6),
                new PremiumMembership("Karan", 12)
        };

        for (Membership membership : memberships) {
            System.out.println("Created: " + membership.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        int[] memberIndexes = {2, 2, 3, 0};
        int[] freezeRequests = {20, 15, 30, 10};

        for (int i = 0; i < memberIndexes.length; i++) {
            Membership membership = memberships[memberIndexes[i]];
            if (membership instanceof Freezable) {
                Freezable freezable = (Freezable) membership;
                try {
                    freezable.freeze(freezeRequests[i]);
                    System.out.println(
                            membership.getName() + ": frozen " + freezable.getFrozenDays() + " day(s)");
                } catch (FreezeLimitException e) {
                    System.out.println(membership.getName() + ": " + e.getMessage());
                }
            } else {
                System.out.println(
                        membership.getName() + ": freezing not available for " + membership.type());
            }
        }

        double total = 0;
        for (Membership membership : memberships) {
            total += membership.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format(Locale.ROOT, "%.2f", total));
    }
}
