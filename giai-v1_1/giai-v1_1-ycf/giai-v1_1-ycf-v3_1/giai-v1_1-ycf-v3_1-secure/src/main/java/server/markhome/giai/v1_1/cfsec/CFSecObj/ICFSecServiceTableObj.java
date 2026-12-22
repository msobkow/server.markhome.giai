/*
 *	server.markhome.giai.v1_1.ycf.v3_1.secure.secure - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Security Services Generated Security Interface And Implementation
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	Project GiAI 1.1 Yorkton Code Fractal 3.1 InterNet Services Generated RAM Storage source components are Licensed under the GiAI Ethical Library General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1
 *	Ethical Commercial Licenses, contact Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool
 *	development plans, arrange payment using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission to extend,
 *	enhance, and possibly modify the licensed code.  The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 InterNet Services Generated RAM Storage is an "ethical" project because all of the source code requires that users, developers, integrators, or distributors of
 *	any kind that rely on code from this code base must comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada,
 *	usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
 *	interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right
 *	to make political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens,
 *	but to anybody who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada
 *	rulings is that the GiAI Ethical license DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the
 *	Canadian Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada
 *	or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *		https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.secure.secure;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsec.*;

public interface ICFSecServiceTableObj
{
	ICFSecSchemaObj getSchema();
	void setSchema( ICFSecSchemaObj value );

	void minimizeMemory();

	String getTableName();
	String getTableDbName();

	Class getObjQualifyingClass();

	/**
	 *	Instantiate a new Service instance.
	 *
	 *	@return	A new instance.
	 */
	ICFSecServiceObj newInstance();

	/**
	 *	Instantiate a new Service edition of the specified Service instance.
	 *
	 *	@return	A new edition.
	 */
	ICFSecServiceEditObj newEditInstance( ICFSecServiceObj orig );

	/**
	 *	Internal use only.
	 */
	ICFSecServiceObj realiseService( ICFSecServiceObj Obj );

	/**
	 *	Internal use only.
	 */
	ICFSecServiceObj createService( ICFSecServiceObj Obj );

	/**
	 *	Read a Service-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Service-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ICFSecServiceObj readService( CFSecServicePKey pkey );

	/**
	 *	Read a Service-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Service-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ICFSecServiceObj readService( CFSecServicePKey pkey,
		boolean forceRead );

	ICFSecServiceObj readCachedService( CFSecServicePKey pkey );

	public void reallyDeepDisposeService( ICFSecServiceObj obj );

	void deepDisposeService( CFSecServicePKey pkey );

	/**
	 *	Internal use only.
	 */
	ICFSecServiceObj lockService( CFSecServicePKey pkey );

	/**
	 *	Return a sorted list of all the Service-derived instances in the database.
	 *
	 *	@return	List of ICFSecServiceObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ICFSecServiceObj> readAllService();

	/**
	 *	Return a sorted map of all the Service-derived instances in the database.
	 *
	 *	@return	List of ICFSecServiceObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ICFSecServiceObj> readAllService( boolean forceRead );

	List<ICFSecServiceObj> readCachedAllService();

	/**
	 *	Return a sorted map of a page of the Service-derived instances in the database.
	 *
	 *	@return	List of ICFSecServiceObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ICFSecServiceObj> pageAllService(Long priorClusterId,
		Long priorServiceId );

	/**
	 *	Get the CFSecServiceObj instance for the primary key attributes.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argServiceId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	CFSecServiceObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ICFSecServiceObj readServiceByIdIdx( long ClusterId,
		long ServiceId );

	/**
	 *	Get the CFSecServiceObj instance for the primary key attributes.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argServiceId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	CFSecServiceObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ICFSecServiceObj readServiceByIdIdx( long ClusterId,
		long ServiceId,
		boolean forceRead );

	/**
	 *	Get the map of CFSecServiceObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	List of CFSecServiceObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<ICFSecServiceObj> readServiceByClusterIdx( long ClusterId );

	/**
	 *	Get the map of CFSecServiceObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	List of CFSecServiceObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<ICFSecServiceObj> readServiceByClusterIdx( long ClusterId,
		boolean forceRead );

	/**
	 *	Get the map of CFSecServiceObj instances sorted by their primary keys for the duplicate HostIdx key.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostNodeId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	List of CFSecServiceObj cached instances sorted by their primary keys for the duplicate HostIdx key,
	 *		which may be an empty set.
	 */
	List<ICFSecServiceObj> readServiceByHostIdx( long ClusterId,
		long HostNodeId );

	/**
	 *	Get the map of CFSecServiceObj instances sorted by their primary keys for the duplicate HostIdx key.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostNodeId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	List of CFSecServiceObj cached instances sorted by their primary keys for the duplicate HostIdx key,
	 *		which may be an empty set.
	 */
	List<ICFSecServiceObj> readServiceByHostIdx( long ClusterId,
		long HostNodeId,
		boolean forceRead );

	/**
	 *	Get the map of CFSecServiceObj instances sorted by their primary keys for the duplicate TypeIdx key.
	 *
	 *	@param	argServiceTypeId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	List of CFSecServiceObj cached instances sorted by their primary keys for the duplicate TypeIdx key,
	 *		which may be an empty set.
	 */
	List<ICFSecServiceObj> readServiceByTypeIdx( int ServiceTypeId );

	/**
	 *	Get the map of CFSecServiceObj instances sorted by their primary keys for the duplicate TypeIdx key.
	 *
	 *	@param	argServiceTypeId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	List of CFSecServiceObj cached instances sorted by their primary keys for the duplicate TypeIdx key,
	 *		which may be an empty set.
	 */
	List<ICFSecServiceObj> readServiceByTypeIdx( int ServiceTypeId,
		boolean forceRead );

	/**
	 *	Get the CFSecServiceObj instance for the unique UTypeIdx key.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostNodeId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argServiceTypeId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	CFSecServiceObj cached instance for the unique UTypeIdx key, or
	 *		null if no such instance exists.
	 */
	ICFSecServiceObj readServiceByUTypeIdx(long ClusterId,
		long HostNodeId,
		int ServiceTypeId );

	/**
	 *	Get the CFSecServiceObj instance for the unique UTypeIdx key.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostNodeId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argServiceTypeId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	CFSecServiceObj refreshed instance for the unique UTypeIdx key, or
	 *		null if no such instance exists.
	 */
	ICFSecServiceObj readServiceByUTypeIdx(long ClusterId,
		long HostNodeId,
		int ServiceTypeId,
		boolean forceRead );

	/**
	 *	Get the CFSecServiceObj instance for the unique UHostPortIdx key.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostNodeId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostPort	The Service key attribute of the instance generating the id.
	 *
	 *	@return	CFSecServiceObj cached instance for the unique UHostPortIdx key, or
	 *		null if no such instance exists.
	 */
	ICFSecServiceObj readServiceByUHostPortIdx(long ClusterId,
		long HostNodeId,
		short HostPort );

	/**
	 *	Get the CFSecServiceObj instance for the unique UHostPortIdx key.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostNodeId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostPort	The Service key attribute of the instance generating the id.
	 *
	 *	@return	CFSecServiceObj refreshed instance for the unique UHostPortIdx key, or
	 *		null if no such instance exists.
	 */
	ICFSecServiceObj readServiceByUHostPortIdx(long ClusterId,
		long HostNodeId,
		short HostPort,
		boolean forceRead );

	ICFSecServiceObj readCachedServiceByIdIdx( long ClusterId,
		long ServiceId );

	List<ICFSecServiceObj> readCachedServiceByClusterIdx( long ClusterId );

	List<ICFSecServiceObj> readCachedServiceByHostIdx( long ClusterId,
		long HostNodeId );

	List<ICFSecServiceObj> readCachedServiceByTypeIdx( int ServiceTypeId );

	ICFSecServiceObj readCachedServiceByUTypeIdx( long ClusterId,
		long HostNodeId,
		int ServiceTypeId );

	ICFSecServiceObj readCachedServiceByUHostPortIdx( long ClusterId,
		long HostNodeId,
		short HostPort );

	void deepDisposeServiceByIdIdx( long ClusterId,
		long ServiceId );

	void deepDisposeServiceByClusterIdx( long ClusterId );

	void deepDisposeServiceByHostIdx( long ClusterId,
		long HostNodeId );

	void deepDisposeServiceByTypeIdx( int ServiceTypeId );

	void deepDisposeServiceByUTypeIdx( long ClusterId,
		long HostNodeId,
		int ServiceTypeId );

	void deepDisposeServiceByUHostPortIdx( long ClusterId,
		long HostNodeId,
		short HostPort );

	/**
	 *	Read a page of data as a List of Service-derived instances sorted by their primary keys,
	 *	as identified by the duplicate ClusterIdx key attributes.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	A List of Service-derived instances sorted by their primary keys,
	 *		as identified by the key attributes, which may be an empty set.
	 */
	List<ICFSecServiceObj> pageServiceByClusterIdx( long ClusterId,
		Long priorClusterId,
		Long priorServiceId );

	/**
	 *	Read a page of data as a List of Service-derived instances sorted by their primary keys,
	 *	as identified by the duplicate HostIdx key attributes.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostNodeId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	A List of Service-derived instances sorted by their primary keys,
	 *		as identified by the key attributes, which may be an empty set.
	 */
	List<ICFSecServiceObj> pageServiceByHostIdx( long ClusterId,
		long HostNodeId,
		Long priorClusterId,
		Long priorServiceId );

	/**
	 *	Read a page of data as a List of Service-derived instances sorted by their primary keys,
	 *	as identified by the duplicate TypeIdx key attributes.
	 *
	 *	@param	argServiceTypeId	The Service key attribute of the instance generating the id.
	 *
	 *	@return	A List of Service-derived instances sorted by their primary keys,
	 *		as identified by the key attributes, which may be an empty set.
	 */
	List<ICFSecServiceObj> pageServiceByTypeIdx( int ServiceTypeId,
		Long priorClusterId,
		Long priorServiceId );

	/**
	 *	Internal use only.
	 */
	ICFSecServiceObj updateService( ICFSecServiceObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteService( ICFSecServiceObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argServiceId	The Service key attribute of the instance generating the id.
	 */
	void deleteServiceByIdIdx( long ClusterId,
		long ServiceId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 */
	void deleteServiceByClusterIdx( long ClusterId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostNodeId	The Service key attribute of the instance generating the id.
	 */
	void deleteServiceByHostIdx( long ClusterId,
		long HostNodeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argServiceTypeId	The Service key attribute of the instance generating the id.
	 */
	void deleteServiceByTypeIdx( int ServiceTypeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostNodeId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argServiceTypeId	The Service key attribute of the instance generating the id.
	 */
	void deleteServiceByUTypeIdx(long ClusterId,
		long HostNodeId,
		int ServiceTypeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argClusterId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostNodeId	The Service key attribute of the instance generating the id.
	 *
	 *	@param	argHostPort	The Service key attribute of the instance generating the id.
	 */
	void deleteServiceByUHostPortIdx(long ClusterId,
		long HostNodeId,
		short HostPort );
}
