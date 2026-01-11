FROM grafana/grafana:8.1.6

USER root
COPY grafana-piechart-panel-1.6.4.any.zip /var/lib/grafana/plugins/
RUN unzip /var/lib/grafana/plugins/grafana-piechart-panel-1.6.4.any.zip -d /var/lib/grafana/plugins/ \
    && rm /var/lib/grafana/plugins/grafana-piechart-panel-1.6.4.any.zip

# chown с правильными UID/GID (472:472 для grafana в Alpine)
RUN chown -R 472:472 /var/lib/grafana/plugins

USER grafana
ADD ./config.ini /etc/grafana/config.ini
