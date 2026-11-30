package se.lexicon.g62springailecture.dto;

/**
 * One Server-Sent Event in the reactive travel guide stream.
 *
 * @param section which part of the guide this is (overview, attractions, food, budget, translation)
 * @param data    the section payload, or null if it failed
 * @param error   an error message if this section could not be generated, otherwise null
 */
public record TravelGuideEvent(String section, Object data, String error) {

    public static TravelGuideEvent of(String section, Object data) {
        return new TravelGuideEvent(section, data, null);
    }

    public static TravelGuideEvent failed(String section, String error) {
        return new TravelGuideEvent(section, null, error);
    }
}
