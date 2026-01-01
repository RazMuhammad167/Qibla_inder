package com.example.qiblafinder.ramandanapiclasses;

import java.io.Serializable;
import java.lang.Double;
import java.lang.Integer;
import java.lang.String;
import java.util.ArrayList;
import java.util.List;

public class RazPrayer implements Serializable {
  private Integer code;

  private ArrayList< Data> data;

  private String status;

  public Integer getCode() {
    return this.code;
  }

  public void setCode(Integer code) {
    this.code = code;
  }

  public ArrayList<  Data> getData(String data) {
    return this.data;
  }

  public void setData(ArrayList<Data> data) {
    this.data = data;
  }

  public String getStatus() {
    return this.status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public static class Data implements Serializable {
    private Date date;

    private Meta meta;

    private Timings timings;

    public Date getDate() {
      return this.date;
    }

    public void setDate(Date date) {
      this.date = date;
    }

    public Meta getMeta() {
      return this.meta;
    }

    public void setMeta(Meta meta) {
      this.meta = meta;
    }

    public Timings getTimings() {
      return this.timings;
    }

    public void setTimings(Timings timings) {
      this.timings = timings;
    }

    public static class Date implements Serializable {
      private String readable;

      private Hijri hijri;

      private Gregorian gregorian;

      private String timestamp;

      public String getReadable() {
        return this.readable;
      }

      public void setReadable(String readable) {
        this.readable = readable;
      }

      public Hijri getHijri() {
        return this.hijri;
      }

      public void setHijri(Hijri hijri) {
        this.hijri = hijri;
      }

      public Gregorian getGregorian() {
        return this.gregorian;
      }

      public void setGregorian(Gregorian gregorian) {
        this.gregorian = gregorian;
      }

      public String getTimestamp() {
        return this.timestamp;
      }

      public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
      }

      public static class Hijri implements Serializable {
        private String date;

        private Month month;

        private String year;

        private String format;

        private Weekday weekday;

        private Designation designation;

        private String day;

        public String getDate() {
          return this.date;
        }

        public void setDate(String date) {
          this.date = date;
        }

        public Month getMonth() {
          return this.month;
        }

        public void setMonth(Month month) {
          this.month = month;
        }

        public String getYear() {
          return this.year;
        }

        public void setYear(String year) {
          this.year = year;
        }

        public String getFormat() {
          return this.format;
        }

        public void setFormat(String format) {
          this.format = format;
        }

        public Weekday getWeekday() {
          return this.weekday;
        }

        public void setWeekday(Weekday weekday) {
          this.weekday = weekday;
        }

        public Designation getDesignation() {
          return this.designation;
        }

        public void setDesignation(Designation designation) {
          this.designation = designation;
        }

        public String getDay() {
          return this.day;
        }

        public void setDay(String day) {
          this.day = day;
        }

        public static class Month implements Serializable {
          private Integer number;

          private String ar;

          private String en;

          public Integer getNumber() {
            return this.number;
          }

          public void setNumber(Integer number) {
            this.number = number;
          }

          public String getAr() {
            return this.ar;
          }

          public void setAr(String ar) {
            this.ar = ar;
          }

          public String getEn() {
            return this.en;
          }

          public void setEn(String en) {
            this.en = en;
          }
        }

        public static class Weekday implements Serializable {
          private String ar;

          private String en;

          public String getAr() {
            return this.ar;
          }

          public void setAr(String ar) {
            this.ar = ar;
          }

          public String getEn() {
            return this.en;
          }

          public void setEn(String en) {
            this.en = en;
          }
        }

        public static class Designation implements Serializable {
          private String expanded;

          private String abbreviated;

          public String getExpanded() {
            return this.expanded;
          }

          public void setExpanded(String expanded) {
            this.expanded = expanded;
          }

          public String getAbbreviated() {
            return this.abbreviated;
          }

          public void setAbbreviated(String abbreviated) {
            this.abbreviated = abbreviated;
          }
        }
      }

      public static class Gregorian implements Serializable {
        private String date;

        private Month month;

        private String year;

        private String format;

        private Weekday weekday;

        private Hijri.Designation designation;

        private String day;

        public String getDate() {
          return this.date;
        }

        public void setDate(String date) {
          this.date = date;
        }

        public Month getMonth() {
          return this.month;
        }

        public void setMonth(Month month) {
          this.month = month;
        }

        public String getYear() {
          return this.year;
        }

        public void setYear(String year) {
          this.year = year;
        }

        public String getFormat() {
          return this.format;
        }

        public void setFormat(String format) {
          this.format = format;
        }

        public Weekday getWeekday() {
          return this.weekday;
        }

        public void setWeekday(Weekday weekday) {
          this.weekday = weekday;
        }

        public Hijri.Designation getDesignation() {
          return this.designation;
        }

        public void setDesignation(Hijri.Designation designation) {
          this.designation = designation;
        }

        public String getDay() {
          return this.day;
        }

        public void setDay(String day) {
          this.day = day;
        }

        public static class Month implements Serializable {
          private Integer number;

          private String en;

          public Integer getNumber() {
            return this.number;
          }

          public void setNumber(Integer number) {
            this.number = number;
          }

          public String getEn() {
            return this.en;
          }

          public void setEn(String en) {
            this.en = en;
          }
        }

        public static class Weekday implements Serializable {
          private String en;

          public String getEn() {
            return this.en;
          }

          public void setEn(String en) {
            this.en = en;
          }
        }
      }
    }

    public static class Meta implements Serializable {
      private Method method;

      private Offset offset;

      private String school;

      private String timezone;

      private String midnightMode;

      private Double latitude;

      private Double longitude;

      private String latitudeAdjustmentMethod;

      public Method getMethod() {
        return this.method;
      }

      public void setMethod(Method method) {
        this.method = method;
      }

      public Offset getOffset() {
        return this.offset;
      }

      public void setOffset(Offset offset) {
        this.offset = offset;
      }

      public String getSchool() {
        return this.school;
      }

      public void setSchool(String school) {
        this.school = school;
      }

      public String getTimezone() {
        return this.timezone;
      }

      public void setTimezone(String timezone) {
        this.timezone = timezone;
      }

      public String getMidnightMode() {
        return this.midnightMode;
      }

      public void setMidnightMode(String midnightMode) {
        this.midnightMode = midnightMode;
      }

      public Double getLatitude() {
        return this.latitude;
      }

      public void setLatitude(Double latitude) {
        this.latitude = latitude;
      }

      public Double getLongitude() {
        return this.longitude;
      }

      public void setLongitude(Double longitude) {
        this.longitude = longitude;
      }

      public String getLatitudeAdjustmentMethod() {
        return this.latitudeAdjustmentMethod;
      }

      public void setLatitudeAdjustmentMethod(String latitudeAdjustmentMethod) {
        this.latitudeAdjustmentMethod = latitudeAdjustmentMethod;
      }

      public static class Method implements Serializable {
        private String name;

        private Location location;

        private Integer id;

        private Params params;

        public String getName() {
          return this.name;
        }

        public void setName(String name) {
          this.name = name;
        }

        public Location getLocation() {
          return this.location;
        }

        public void setLocation(Location location) {
          this.location = location;
        }

        public Integer getId() {
          return this.id;
        }

        public void setId(Integer id) {
          this.id = id;
        }

        public Params getParams() {
          return this.params;
        }

        public void setParams(Params params) {
          this.params = params;
        }

        public static class Location implements Serializable {
          private Double latitude;

          private Double longitude;

          public Double getLatitude() {
            return this.latitude;
          }

          public void setLatitude(Double latitude) {
            this.latitude = latitude;
          }

          public Double getLongitude() {
            return this.longitude;
          }

          public void setLongitude(Double longitude) {
            this.longitude = longitude;
          }
        }

        public static class Params implements Serializable {
          private Integer Isha;

          private Integer Fajr;

          public Integer getIsha() {
            return this.Isha;
          }

          public void setIsha(Integer Isha) {
            this.Isha = Isha;
          }

          public Integer getFajr() {
            return this.Fajr;
          }

          public void setFajr(Integer Fajr) {
            this.Fajr = Fajr;
          }
        }
      }

      public static class Offset implements Serializable {
        private Integer Sunset;

        private Integer Asr;

        private Integer Isha;

        private Integer Fajr;

        private Integer Dhuhr;

        private Integer Maghrib;

        private Integer Sunrise;

        private Integer Midnight;

        private Integer Imsak;

        public Integer getSunset() {
          return this.Sunset;
        }

        public void setSunset(Integer Sunset) {
          this.Sunset = Sunset;
        }

        public Integer getAsr() {
          return this.Asr;
        }

        public void setAsr(Integer Asr) {
          this.Asr = Asr;
        }

        public Integer getIsha() {
          return this.Isha;
        }

        public void setIsha(Integer Isha) {
          this.Isha = Isha;
        }

        public Integer getFajr() {
          return this.Fajr;
        }

        public void setFajr(Integer Fajr) {
          this.Fajr = Fajr;
        }

        public Integer getDhuhr() {
          return this.Dhuhr;
        }

        public void setDhuhr(Integer Dhuhr) {
          this.Dhuhr = Dhuhr;
        }

        public Integer getMaghrib() {
          return this.Maghrib;
        }

        public void setMaghrib(Integer Maghrib) {
          this.Maghrib = Maghrib;
        }

        public Integer getSunrise() {
          return this.Sunrise;
        }

        public void setSunrise(Integer Sunrise) {
          this.Sunrise = Sunrise;
        }

        public Integer getMidnight() {
          return this.Midnight;
        }

        public void setMidnight(Integer Midnight) {
          this.Midnight = Midnight;
        }

        public Integer getImsak() {
          return this.Imsak;
        }

        public void setImsak(Integer Imsak) {
          this.Imsak = Imsak;
        }
      }
    }

    public static class Timings implements Serializable {
      private String Sunset;

      private String Asr;

      private String Isha;

      private String Fajr;

      private String Dhuhr;

      private String Maghrib;

      private String Lastthird;

      private String Firstthird;

      private String Sunrise;

      private String Midnight;

      private String Imsak;

      public String getSunset() {
        return this.Sunset;
      }

      public void setSunset(String Sunset) {
        this.Sunset = Sunset;
      }

      public String getAsr() {
        return this.Asr;
      }

      public void setAsr(String Asr) {
        this.Asr = Asr;
      }

      public String getIsha() {
        return this.Isha;
      }

      public void setIsha(String Isha) {
        this.Isha = Isha;
      }

      public String getFajr() {
        return this.Fajr;
      }

      public void setFajr(String Fajr) {
        this.Fajr = Fajr;
      }

      public String getDhuhr() {
        return this.Dhuhr;
      }

      public void setDhuhr(String Dhuhr) {
        this.Dhuhr = Dhuhr;
      }

      public String getMaghrib() {
        return this.Maghrib;
      }

      public void setMaghrib(String Maghrib) {
        this.Maghrib = Maghrib;
      }

      public String getLastthird() {
        return this.Lastthird;
      }

      public void setLastthird(String Lastthird) {
        this.Lastthird = Lastthird;
      }

      public String getFirstthird() {
        return this.Firstthird;
      }

      public void setFirstthird(String Firstthird) {
        this.Firstthird = Firstthird;
      }

      public String getSunrise() {
        return this.Sunrise;
      }

      public void setSunrise(String Sunrise) {
        this.Sunrise = Sunrise;
      }

      public String getMidnight() {
        return this.Midnight;
      }

      public void setMidnight(String Midnight) {
        this.Midnight = Midnight;
      }

      public String getImsak() {
        return this.Imsak;
      }

      public void setImsak(String Imsak) {
        this.Imsak = Imsak;
      }
    }
  }
}
