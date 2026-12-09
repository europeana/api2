package eu.europeana.api2.model.utils;

import org.apache.logging.log4j.LogManager;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/**
 * @deprecated We'll stop using Google Analytics soon
 */
@Deprecated(since = "May 2021")
public class LinkUtils {

	/**
	 * Adds API campaign tracking parameters to the specified URL.
	 *
	 * @param url the URL to which the campaign tracking parameters are appended
	 * @param wskey the web service key used to generate the campaign identifier
	 * @return the URL with appended campaign tracking parameters
	 */
	public static String addCampaignCodes(String url, String wskey) {
		StringBuilder s = new StringBuilder(url);
		s.append("?utm_source=api");
		s.append("&utm_medium=api");
		String utmCampaign = generateMD5(wskey);
		if (utmCampaign != null) {
			s.append("&utm_campaign=");
			s.append(utmCampaign);
		}
		return s.toString();
	}

	/**
	 * Generates the MD5 hash of the specified value using UTF-8 encoding.
	 *
	 * @param value the value to hash
	 * @return the hexadecimal MD5 hash, or {@code null} if the MD5 algorithm is unavailable
	 */
	private static String generateMD5(String value) {
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			byte[] digest = md.digest(value.getBytes(StandardCharsets.UTF_8));
			return HexFormat.of().formatHex(digest);
		} catch (NoSuchAlgorithmException e) {
			LogManager.getLogger(LinkUtils.class).error("Unable to generate MD5 hash of value {}", value);
		}
		return null;
	}
}
