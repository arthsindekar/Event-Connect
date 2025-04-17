package view;

import controller.Features;

public interface EventConnectView {
  void outputResponse(String data);
  void addFeatures(Features features);
  void refreshEventOrganiser(Features features);
  void refreshPerformer(Features features);
}
