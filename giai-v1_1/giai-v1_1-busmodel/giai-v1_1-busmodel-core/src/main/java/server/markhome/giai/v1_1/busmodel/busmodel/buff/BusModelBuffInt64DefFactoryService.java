
// Description: Java 25 Factory service implementation for Int64Def buffers

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.busmodel.busmodel.buff;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.fractal.gikbpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	Java 25 Factory service implementation for Int64Def buffers.
 */
@Service("busmodel11BuffInt64DefFactoryService")
public class BusModelBuffInt64DefFactoryService
	implements IBusModelInt64DefFactory
{
	public BusModelBuffInt64DefFactoryService() {
	}

	@Override
	public IBusModelInt64Def newRec() {
		IBusModelInt64Def rec =
			new BusModelBuffInt64Def();
		return( rec );
	}

	public BusModelBuffInt64Def ensureRec(IBusModelInt64Def rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffInt64Def) {
			return ((BusModelBuffInt64Def)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelInt64Def.CLASS_CODE: {
					BusModelBuffInt64Def mapped = new BusModelBuffInt64Def();
					mapped.set(rec);
					return(mapped); }
				case IBusModelInt64Type.CLASS_CODE: {
					BusModelBuffInt64Type mapped = new BusModelBuffInt64Type();
					mapped.set((IBusModelInt64Type)rec);
					return(mapped); }
				case IBusModelId64Gen.CLASS_CODE: {
					BusModelBuffId64Gen mapped = new BusModelBuffId64Gen();
					mapped.set((IBusModelId64Gen)rec);
					return(mapped); }
				case IBusModelInt64Col.CLASS_CODE: {
					BusModelBuffInt64Col mapped = new BusModelBuffInt64Col();
					mapped.set((IBusModelInt64Col)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt64Def",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt64Def");
			}
		}
	}

	@Override
	public IBusModelInt64DefH newHRec() {
		IBusModelInt64DefH hrec =
			new BusModelBuffInt64DefH();
		return( hrec );
	}

	public BusModelBuffInt64DefH ensureHRec(IBusModelInt64DefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffInt64DefH) {
			return ((BusModelBuffInt64DefH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelInt64Def.CLASS_CODE: {
					BusModelBuffInt64DefH mapped = new BusModelBuffInt64DefH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelInt64Type.CLASS_CODE: {
					BusModelBuffInt64TypeH mapped = new BusModelBuffInt64TypeH();
					mapped.set((IBusModelInt64TypeH)hrec);
					return(mapped); }
				case IBusModelId64Gen.CLASS_CODE: {
					BusModelBuffId64GenH mapped = new BusModelBuffId64GenH();
					mapped.set((IBusModelId64GenH)hrec);
					return(mapped); }
				case IBusModelInt64Col.CLASS_CODE: {
					BusModelBuffInt64ColH mapped = new BusModelBuffInt64ColH();
					mapped.set((IBusModelInt64ColH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt64Def",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt64Def");
			}
		}
	}
}
