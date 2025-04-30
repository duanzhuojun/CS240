package labs.applications;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeMap;
import java.util.TreeSet;
import java.awt.geom.Point2D;

public class Applications {

  ////////////////////////////////////////////////////////////////////////
  // 1. Duplicate Tracker
  public static class DuplicateTracker {

    private HashSet<Integer> ids;
    private TreeSet<Integer> duplicates;

    public DuplicateTracker() {
      ids = new HashSet<>();
      duplicates = new TreeSet<>();
    }

    public void addID(int id) {
      if (ids.contains(id)) {
        duplicates.add(id);
      } else {
        ids.add(id);
      }
    }

    public List<Integer> getDuplicates() {
      return new ArrayList<Integer>(duplicates);
    }
  }

  ////////////////////////////////////////////////////////////////////////
  // 2. Job Sequencer
  public static class JobSequencer {

    private HashMap<String, ArrayDeque<Integer>> jobQueues;

    public JobSequencer() {
      jobQueues = new HashMap<>();
    }

    public void addJob(String jobType, int jobID) {
      if (!jobQueues.containsKey(jobType)) {
        jobQueues.put(jobType, new ArrayDeque<>());
      }
      jobQueues.get(jobType).add(jobID);
    }

    public int nextJob(String jobType) {
      return jobQueues.get(jobType).pop();
    }
  }

  ////////////////////////////////////////////////////////////////////////
  // 3. Event Sequencer
  public static class EventSequencer {

    private class Event implements Comparable<Event> {
      private int timeStamp;
      private String event;

      public Event(int timeStamp, String event) {
        this.timeStamp = timeStamp;
        this.event = event;
      }

      public int getTimeStamp() {
        return timeStamp;
      }

      public String getEvent() {
        return event;
      }

      @Override
      public int compareTo(Event other) {
        return this.timeStamp - other.timeStamp;
      }
    }

    private PriorityQueue<Event> eventQueue;
    private int currentTime;

    public EventSequencer() {
      eventQueue = new PriorityQueue<>();
      currentTime = -1;
    }

    public void addEvent(int timeStamp, String event) {
      if (timeStamp > currentTime) {
        eventQueue.add(new Event(timeStamp, event));
      }
    }

    public String nextEvent() {
      Event nextEvent = eventQueue.poll();

      if (nextEvent != null) {
        currentTime = nextEvent.getTimeStamp();
        return nextEvent.getEvent();
      }

      return null;
    }
  }

  ////////////////////////////////////////////////////////////////////////
  // 4. Triage
  public static class TriageTracker {

    private class Patient implements Comparable<Patient> {
      private String id;
      private int priority;

      public Patient(String id, int priority) {
        this.id = id;
        this.priority = priority;
      }

      public String getId() {
        return id;
      }

      @Override
      public int compareTo(Patient other) {
        return other.priority - this.priority;
      }
    }

    private HashSet<String> patients;
    private PriorityQueue<Patient> patientQueue;

    public TriageTracker() {
      patients = new HashSet<>();
      patientQueue = new PriorityQueue<>();
    }

    public void addPatient(String id, int priority) {
      patients.add(id);
      patientQueue.add(new Patient(id, priority));
    }

    public String nextPatient() {
      while (!patientQueue.isEmpty()) {
        Patient nextPatient = patientQueue.poll();
        String id = nextPatient.getId();

        if (patients.contains(id)) {
          patients.remove(id);
          return id;
        }
      }

      return null;
    }

    public void removePatient(String id) {
      patients.remove(id);
    }
  }

  ////////////////////////////////////////////////////////////////////////
  // 5. Neighbors
  public static class NeighborCounter {

    private TreeMap<Double, TreeMap<Double, Point2D.Double>> points;

    public NeighborCounter() {
      points = new TreeMap<>();
    }

    public void addPoint(double x, double y) {
      points.computeIfAbsent(x, k -> new TreeMap<>()).put(y, new Point2D.Double(x, y));
    }

    public int numNeighbors(double x, double y, double radius) {
      int count = 0;
      double radiusSquared = radius * radius;

      // Define the range to search within
      double minX = x - radius;
      double maxX = x + radius;
      double minY = y - radius;
      double maxY = y + radius;

      // Iterate over the x-range
      for (Map.Entry<Double, TreeMap<Double, Point2D.Double>> xEntry : points
          .subMap(minX, true, maxX, true).entrySet()) {
        // Iterate over the y-range within the current x-range
        for (Map.Entry<Double, Point2D.Double> yEntry : xEntry.getValue()
            .subMap(minY, true, maxY, true).entrySet()) {
          Point2D.Double point = yEntry.getValue();
          if (point.distanceSq(x, y) <= radiusSquared) {
            count++;
          }
        }
      }

      return count;
    }
  }
}
