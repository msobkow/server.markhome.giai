// Description: Java 25 Table Object implementation for ToolSet.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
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

package server.markhome.giai.v1_1.gikb.gikbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbToolSetTableObj
	implements IGiKbToolSetTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbToolSet.CLASS_CODE;
	protected static final int backingClassCode = IGiKbToolSet.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> members;
	private Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> allToolSet;
	private Map< IGiKbToolSetByNameIdxKey,
		IGiKbToolSetObj > indexByNameIdx;
	private Map< IGiKbToolSetByTool0IdxKey,
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > > indexByTool0Idx;
	private Map< IGiKbToolSetByTool1IdxKey,
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > > indexByTool1Idx;
	private Map< IGiKbToolSetByTool2IdxKey,
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > > indexByTool2Idx;
	private Map< IGiKbToolSetByTool3IdxKey,
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > > indexByTool3Idx;
	private Map< IGiKbToolSetByTool4IdxKey,
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > > indexByTool4Idx;
	private Map< IGiKbToolSetByTool5IdxKey,
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > > indexByTool5Idx;
	private Map< IGiKbToolSetByTool6IdxKey,
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > > indexByTool6Idx;
	private Map< IGiKbToolSetByTool7IdxKey,
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > > indexByTool7Idx;
	public static String TABLE_NAME = "ToolSet";
	public static String TABLE_DBNAME = "kbtoolset";

	public GiKbToolSetTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolSetObj>();
		allToolSet = null;
		indexByNameIdx = null;
		indexByTool0Idx = null;
		indexByTool1Idx = null;
		indexByTool2Idx = null;
		indexByTool3Idx = null;
		indexByTool4Idx = null;
		indexByTool5Idx = null;
		indexByTool6Idx = null;
		indexByTool7Idx = null;
	}

	public GiKbToolSetTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolSetObj>();
		allToolSet = null;
		indexByNameIdx = null;
		indexByTool0Idx = null;
		indexByTool1Idx = null;
		indexByTool2Idx = null;
		indexByTool3Idx = null;
		indexByTool4Idx = null;
		indexByTool5Idx = null;
		indexByTool6Idx = null;
		indexByTool7Idx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbToolSetTableObj.getRuntimeClassCode();
	}	

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	public static int getBackingClassCode() {
		return( backingClassCode );
	}

	/**
	 *	Get the runtime class code for this table; this value is only stable after the application is fully initialized.
	 *
	 *	@return runtimeClassCode
	 */
	public static int getRuntimeClassCode() {
		return( runtimeClassCode );
	}

	/**
	 *	Set the runtime class code for this table; this is done only during application initialization by the SchemaObj's <tt>initClassCodes()</tt> static method,
	 *	which will only set the class codes once and never again.  Once set, the class codes are immutable within the application.
	 *	Application programmers should never invoke this method, so it has package access only.
	 *
	 *	@param	argNewClassCode	The runtime class code to be used by clients and integrated application logic to identify this table of this schema.
	 */
	static void setRuntimeClassCode(int argNewClassCode ) {
		if (argNewClassCode <= 0) {
			throw new CFArgumentUnderflowException(GiKbToolSetTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = (IGiKbSchemaObj)value;
	}

	@Override
	public String getTableName() {
		return( TABLE_NAME );
	}

	@Override
	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	@Override
	public Class getObjQualifyingClass() {
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allToolSet = null;
		indexByNameIdx = null;
		indexByTool0Idx = null;
		indexByTool1Idx = null;
		indexByTool2Idx = null;
		indexByTool3Idx = null;
		indexByTool4Idx = null;
		indexByTool5Idx = null;
		indexByTool6Idx = null;
		indexByTool7Idx = null;
		List<IGiKbToolSetObj> toForget = new LinkedList<IGiKbToolSetObj>();
		IGiKbToolSetObj cur = null;
		Iterator<IGiKbToolSetObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbToolSetObj.
	 */
	@Override
	public IGiKbToolSetObj newInstance() {
		IGiKbToolSetObj inst = new GiKbToolSetObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbToolSetObj.
	 */
	@Override
	public IGiKbToolSetEditObj newEditInstance( IGiKbToolSetObj orig ) {
		IGiKbToolSetEditObj edit = new GiKbToolSetEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbToolSetObj constructByClassCode( int backingClassCode ) {
		IGiKbToolSetObj obj = null;
		if( backingClassCode == IGiKbToolSet.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getToolSetTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbToolSetObj realiseToolSet( IGiKbToolSetObj Obj ) {
		IGiKbToolSetObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IGiKbToolSetObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbToolSetObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByNameIdx != null ) {
				IGiKbToolSetByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			if( indexByTool0Idx != null ) {
				IGiKbToolSetByTool0IdxKey keyTool0Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool0IdxKey();
				keyTool0Idx.setRequiredToolId0( keepObj.getRequiredToolId0() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool0Idx = indexByTool0Idx.get( keyTool0Idx );
				if( mapTool0Idx != null ) {
					mapTool0Idx.remove( keepObj.getPKey() );
					if( mapTool0Idx.size() <= 0 ) {
						indexByTool0Idx.remove( keyTool0Idx );
					}
				}
			}

			if( indexByTool1Idx != null ) {
				IGiKbToolSetByTool1IdxKey keyTool1Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool1IdxKey();
				keyTool1Idx.setOptionalToolId1( keepObj.getOptionalToolId1() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool1Idx = indexByTool1Idx.get( keyTool1Idx );
				if( mapTool1Idx != null ) {
					mapTool1Idx.remove( keepObj.getPKey() );
					if( mapTool1Idx.size() <= 0 ) {
						indexByTool1Idx.remove( keyTool1Idx );
					}
				}
			}

			if( indexByTool2Idx != null ) {
				IGiKbToolSetByTool2IdxKey keyTool2Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool2IdxKey();
				keyTool2Idx.setOptionalToolId2( keepObj.getOptionalToolId2() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool2Idx = indexByTool2Idx.get( keyTool2Idx );
				if( mapTool2Idx != null ) {
					mapTool2Idx.remove( keepObj.getPKey() );
					if( mapTool2Idx.size() <= 0 ) {
						indexByTool2Idx.remove( keyTool2Idx );
					}
				}
			}

			if( indexByTool3Idx != null ) {
				IGiKbToolSetByTool3IdxKey keyTool3Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool3IdxKey();
				keyTool3Idx.setOptionalToolId3( keepObj.getOptionalToolId3() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool3Idx = indexByTool3Idx.get( keyTool3Idx );
				if( mapTool3Idx != null ) {
					mapTool3Idx.remove( keepObj.getPKey() );
					if( mapTool3Idx.size() <= 0 ) {
						indexByTool3Idx.remove( keyTool3Idx );
					}
				}
			}

			if( indexByTool4Idx != null ) {
				IGiKbToolSetByTool4IdxKey keyTool4Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool4IdxKey();
				keyTool4Idx.setOptionalToolId4( keepObj.getOptionalToolId4() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool4Idx = indexByTool4Idx.get( keyTool4Idx );
				if( mapTool4Idx != null ) {
					mapTool4Idx.remove( keepObj.getPKey() );
					if( mapTool4Idx.size() <= 0 ) {
						indexByTool4Idx.remove( keyTool4Idx );
					}
				}
			}

			if( indexByTool5Idx != null ) {
				IGiKbToolSetByTool5IdxKey keyTool5Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool5IdxKey();
				keyTool5Idx.setOptionalToolId5( keepObj.getOptionalToolId5() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool5Idx = indexByTool5Idx.get( keyTool5Idx );
				if( mapTool5Idx != null ) {
					mapTool5Idx.remove( keepObj.getPKey() );
					if( mapTool5Idx.size() <= 0 ) {
						indexByTool5Idx.remove( keyTool5Idx );
					}
				}
			}

			if( indexByTool6Idx != null ) {
				IGiKbToolSetByTool6IdxKey keyTool6Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool6IdxKey();
				keyTool6Idx.setOptionalToolId6( keepObj.getOptionalToolId6() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool6Idx = indexByTool6Idx.get( keyTool6Idx );
				if( mapTool6Idx != null ) {
					mapTool6Idx.remove( keepObj.getPKey() );
					if( mapTool6Idx.size() <= 0 ) {
						indexByTool6Idx.remove( keyTool6Idx );
					}
				}
			}

			if( indexByTool7Idx != null ) {
				IGiKbToolSetByTool7IdxKey keyTool7Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool7IdxKey();
				keyTool7Idx.setOptionalToolId7( keepObj.getOptionalToolId7() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool7Idx = indexByTool7Idx.get( keyTool7Idx );
				if( mapTool7Idx != null ) {
					mapTool7Idx.remove( keepObj.getPKey() );
					if( mapTool7Idx.size() <= 0 ) {
						indexByTool7Idx.remove( keyTool7Idx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByNameIdx != null ) {
				IGiKbToolSetByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( indexByTool0Idx != null ) {
				IGiKbToolSetByTool0IdxKey keyTool0Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool0IdxKey();
				keyTool0Idx.setRequiredToolId0( keepObj.getRequiredToolId0() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool0Idx = indexByTool0Idx.get( keyTool0Idx );
				if( mapTool0Idx != null ) {
					mapTool0Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool1Idx != null ) {
				IGiKbToolSetByTool1IdxKey keyTool1Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool1IdxKey();
				keyTool1Idx.setOptionalToolId1( keepObj.getOptionalToolId1() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool1Idx = indexByTool1Idx.get( keyTool1Idx );
				if( mapTool1Idx != null ) {
					mapTool1Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool2Idx != null ) {
				IGiKbToolSetByTool2IdxKey keyTool2Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool2IdxKey();
				keyTool2Idx.setOptionalToolId2( keepObj.getOptionalToolId2() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool2Idx = indexByTool2Idx.get( keyTool2Idx );
				if( mapTool2Idx != null ) {
					mapTool2Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool3Idx != null ) {
				IGiKbToolSetByTool3IdxKey keyTool3Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool3IdxKey();
				keyTool3Idx.setOptionalToolId3( keepObj.getOptionalToolId3() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool3Idx = indexByTool3Idx.get( keyTool3Idx );
				if( mapTool3Idx != null ) {
					mapTool3Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool4Idx != null ) {
				IGiKbToolSetByTool4IdxKey keyTool4Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool4IdxKey();
				keyTool4Idx.setOptionalToolId4( keepObj.getOptionalToolId4() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool4Idx = indexByTool4Idx.get( keyTool4Idx );
				if( mapTool4Idx != null ) {
					mapTool4Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool5Idx != null ) {
				IGiKbToolSetByTool5IdxKey keyTool5Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool5IdxKey();
				keyTool5Idx.setOptionalToolId5( keepObj.getOptionalToolId5() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool5Idx = indexByTool5Idx.get( keyTool5Idx );
				if( mapTool5Idx != null ) {
					mapTool5Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool6Idx != null ) {
				IGiKbToolSetByTool6IdxKey keyTool6Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool6IdxKey();
				keyTool6Idx.setOptionalToolId6( keepObj.getOptionalToolId6() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool6Idx = indexByTool6Idx.get( keyTool6Idx );
				if( mapTool6Idx != null ) {
					mapTool6Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool7Idx != null ) {
				IGiKbToolSetByTool7IdxKey keyTool7Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool7IdxKey();
				keyTool7Idx.setOptionalToolId7( keepObj.getOptionalToolId7() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool7Idx = indexByTool7Idx.get( keyTool7Idx );
				if( mapTool7Idx != null ) {
					mapTool7Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allToolSet != null ) {
				allToolSet.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allToolSet != null ) {
				allToolSet.put( keepObj.getPKey(), keepObj );
			}

			if( indexByNameIdx != null ) {
				IGiKbToolSetByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( indexByTool0Idx != null ) {
				IGiKbToolSetByTool0IdxKey keyTool0Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool0IdxKey();
				keyTool0Idx.setRequiredToolId0( keepObj.getRequiredToolId0() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool0Idx = indexByTool0Idx.get( keyTool0Idx );
				if( mapTool0Idx != null ) {
					mapTool0Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool1Idx != null ) {
				IGiKbToolSetByTool1IdxKey keyTool1Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool1IdxKey();
				keyTool1Idx.setOptionalToolId1( keepObj.getOptionalToolId1() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool1Idx = indexByTool1Idx.get( keyTool1Idx );
				if( mapTool1Idx != null ) {
					mapTool1Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool2Idx != null ) {
				IGiKbToolSetByTool2IdxKey keyTool2Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool2IdxKey();
				keyTool2Idx.setOptionalToolId2( keepObj.getOptionalToolId2() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool2Idx = indexByTool2Idx.get( keyTool2Idx );
				if( mapTool2Idx != null ) {
					mapTool2Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool3Idx != null ) {
				IGiKbToolSetByTool3IdxKey keyTool3Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool3IdxKey();
				keyTool3Idx.setOptionalToolId3( keepObj.getOptionalToolId3() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool3Idx = indexByTool3Idx.get( keyTool3Idx );
				if( mapTool3Idx != null ) {
					mapTool3Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool4Idx != null ) {
				IGiKbToolSetByTool4IdxKey keyTool4Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool4IdxKey();
				keyTool4Idx.setOptionalToolId4( keepObj.getOptionalToolId4() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool4Idx = indexByTool4Idx.get( keyTool4Idx );
				if( mapTool4Idx != null ) {
					mapTool4Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool5Idx != null ) {
				IGiKbToolSetByTool5IdxKey keyTool5Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool5IdxKey();
				keyTool5Idx.setOptionalToolId5( keepObj.getOptionalToolId5() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool5Idx = indexByTool5Idx.get( keyTool5Idx );
				if( mapTool5Idx != null ) {
					mapTool5Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool6Idx != null ) {
				IGiKbToolSetByTool6IdxKey keyTool6Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool6IdxKey();
				keyTool6Idx.setOptionalToolId6( keepObj.getOptionalToolId6() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool6Idx = indexByTool6Idx.get( keyTool6Idx );
				if( mapTool6Idx != null ) {
					mapTool6Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTool7Idx != null ) {
				IGiKbToolSetByTool7IdxKey keyTool7Idx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool7IdxKey();
				keyTool7Idx.setOptionalToolId7( keepObj.getOptionalToolId7() );
				Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj > mapTool7Idx = indexByTool7Idx.get( keyTool7Idx );
				if( mapTool7Idx != null ) {
					mapTool7Idx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbToolSetObj createToolSet( IGiKbToolSetObj Obj ) {
		IGiKbToolSetObj obj = Obj;
		IGiKbToolSet rec = obj.getToolSetRec();
		schema.getGiKbBackingStore().getTableToolSet().createToolSet(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbToolSetObj readToolSet( $implCommaIJavaOptAtomType$ pkey ) {
		return( readToolSet( pkey, false ) );
	}

	@Override
	public IGiKbToolSetObj readToolSet( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IGiKbToolSetObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbToolSet readRec = schema.getGiKbBackingStore().getTableToolSet().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getToolSetTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbToolSetObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbToolSetObj readCachedToolSet( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbToolSetObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeToolSet( IGiKbToolSetObj obj )
	{
		final String S_ProcName = "GiKbToolSetTableObj.reallyDeepDisposeToolSet() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IGiKbToolSetObj existing = readCachedToolSet( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbToolSetByNameIdxKey keyNameIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		IGiKbToolSetByTool0IdxKey keyTool0Idx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool0IdxKey();
		keyTool0Idx.setRequiredToolId0( existing.getRequiredToolId0() );

		IGiKbToolSetByTool1IdxKey keyTool1Idx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool1IdxKey();
		keyTool1Idx.setOptionalToolId1( existing.getOptionalToolId1() );

		IGiKbToolSetByTool2IdxKey keyTool2Idx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool2IdxKey();
		keyTool2Idx.setOptionalToolId2( existing.getOptionalToolId2() );

		IGiKbToolSetByTool3IdxKey keyTool3Idx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool3IdxKey();
		keyTool3Idx.setOptionalToolId3( existing.getOptionalToolId3() );

		IGiKbToolSetByTool4IdxKey keyTool4Idx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool4IdxKey();
		keyTool4Idx.setOptionalToolId4( existing.getOptionalToolId4() );

		IGiKbToolSetByTool5IdxKey keyTool5Idx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool5IdxKey();
		keyTool5Idx.setOptionalToolId5( existing.getOptionalToolId5() );

		IGiKbToolSetByTool6IdxKey keyTool6Idx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool6IdxKey();
		keyTool6Idx.setOptionalToolId6( existing.getOptionalToolId6() );

		IGiKbToolSetByTool7IdxKey keyTool7Idx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool7IdxKey();
		keyTool7Idx.setOptionalToolId7( existing.getOptionalToolId7() );



		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}

		if( indexByTool0Idx != null ) {
			if( indexByTool0Idx.containsKey( keyTool0Idx ) ) {
				indexByTool0Idx.get( keyTool0Idx ).remove( pkey );
				if( indexByTool0Idx.get( keyTool0Idx ).size() <= 0 ) {
					indexByTool0Idx.remove( keyTool0Idx );
				}
			}
		}

		if( indexByTool1Idx != null ) {
			if( indexByTool1Idx.containsKey( keyTool1Idx ) ) {
				indexByTool1Idx.get( keyTool1Idx ).remove( pkey );
				if( indexByTool1Idx.get( keyTool1Idx ).size() <= 0 ) {
					indexByTool1Idx.remove( keyTool1Idx );
				}
			}
		}

		if( indexByTool2Idx != null ) {
			if( indexByTool2Idx.containsKey( keyTool2Idx ) ) {
				indexByTool2Idx.get( keyTool2Idx ).remove( pkey );
				if( indexByTool2Idx.get( keyTool2Idx ).size() <= 0 ) {
					indexByTool2Idx.remove( keyTool2Idx );
				}
			}
		}

		if( indexByTool3Idx != null ) {
			if( indexByTool3Idx.containsKey( keyTool3Idx ) ) {
				indexByTool3Idx.get( keyTool3Idx ).remove( pkey );
				if( indexByTool3Idx.get( keyTool3Idx ).size() <= 0 ) {
					indexByTool3Idx.remove( keyTool3Idx );
				}
			}
		}

		if( indexByTool4Idx != null ) {
			if( indexByTool4Idx.containsKey( keyTool4Idx ) ) {
				indexByTool4Idx.get( keyTool4Idx ).remove( pkey );
				if( indexByTool4Idx.get( keyTool4Idx ).size() <= 0 ) {
					indexByTool4Idx.remove( keyTool4Idx );
				}
			}
		}

		if( indexByTool5Idx != null ) {
			if( indexByTool5Idx.containsKey( keyTool5Idx ) ) {
				indexByTool5Idx.get( keyTool5Idx ).remove( pkey );
				if( indexByTool5Idx.get( keyTool5Idx ).size() <= 0 ) {
					indexByTool5Idx.remove( keyTool5Idx );
				}
			}
		}

		if( indexByTool6Idx != null ) {
			if( indexByTool6Idx.containsKey( keyTool6Idx ) ) {
				indexByTool6Idx.get( keyTool6Idx ).remove( pkey );
				if( indexByTool6Idx.get( keyTool6Idx ).size() <= 0 ) {
					indexByTool6Idx.remove( keyTool6Idx );
				}
			}
		}

		if( indexByTool7Idx != null ) {
			if( indexByTool7Idx.containsKey( keyTool7Idx ) ) {
				indexByTool7Idx.get( keyTool7Idx ).remove( pkey );
				if( indexByTool7Idx.get( keyTool7Idx ).size() <= 0 ) {
					indexByTool7Idx.remove( keyTool7Idx );
				}
			}
		}


	}
	@Override
	public void deepDisposeToolSet( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbToolSetObj obj = readCachedToolSet( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbToolSetObj lockToolSet( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbToolSetObj locked = null;
		IGiKbToolSet lockRec = schema.getGiKbBackingStore().getTableToolSet().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getToolSetTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbToolSetObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockToolSet", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbToolSetObj> readAllToolSet() {
		return( readAllToolSet( false ) );
	}

	@Override
	public List<IGiKbToolSetObj> readAllToolSet( boolean forceRead ) {
		final String S_ProcName = "readAllToolSet";
		if( ( allToolSet == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> map = new HashMap<$implCommaIJavaOptAtomType$,IGiKbToolSetObj>();
			allToolSet = map;
			IGiKbToolSet[] recList = schema.getGiKbBackingStore().getTableToolSet().readAllDerived( null );
			IGiKbToolSet rec;
			IGiKbToolSetObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbToolSetObj realised = (IGiKbToolSetObj)obj.realise();
			}
		}
		int len = allToolSet.size();
		IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
		Iterator<IGiKbToolSetObj> valIter = allToolSet.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbToolSetObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbToolSetObj> readCachedAllToolSet() {
		final String S_ProcName = "readCachedAllToolSet";
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>();
		if( allToolSet != null ) {
			int len = allToolSet.size();
			IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
			Iterator<IGiKbToolSetObj> valIter = allToolSet.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbToolSetObj readToolSetByIdIdx( short Id )
	{
		return( readToolSetByIdIdx( Id,
			false ) );
	}

	@Override
	public IGiKbToolSetObj readToolSetByIdIdx( short Id, boolean forceRead )
	{
		IGiKbToolSetObj obj = readToolSet( Id, forceRead );
		return( obj );
	}

	@Override
	public IGiKbToolSetObj readToolSetByNameIdx( String Name )
	{
		return( readToolSetByNameIdx( Name,
			false ) );
	}

	@Override
	public IGiKbToolSetObj readToolSetByNameIdx( String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbToolSetByNameIdxKey,
				IGiKbToolSetObj >();
		}
		IGiKbToolSetByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByNameIdxKey();
		key.setRequiredName( Name );
		IGiKbToolSetObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IGiKbToolSet rec = schema.getGiKbBackingStore().getTableToolSet().readDerivedByNameIdx( null,
				Name );
			if( rec != null ) {
				obj = schema.getToolSetTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbToolSetObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool0Idx( short ToolId0 )
	{
		return( readToolSetByTool0Idx( ToolId0,
			false ) );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool0Idx( short ToolId0,
		boolean forceRead )
	{
		final String S_ProcName = "readToolSetByTool0Idx";
		IGiKbToolSetByTool0IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool0IdxKey();
		key.setRequiredToolId0( ToolId0 );
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
		if( indexByTool0Idx == null ) {
			indexByTool0Idx = new HashMap< IGiKbToolSetByTool0IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( ( ! forceRead ) && indexByTool0Idx.containsKey( key ) ) {
			dict = indexByTool0Idx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolSetObj>();
			IGiKbToolSetObj obj;
			IGiKbToolSet[] recList = schema.getGiKbBackingStore().getTableToolSet().readDerivedByTool0Idx( null,
				ToolId0 );
			IGiKbToolSet rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getToolSetTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbToolSetObj realised = (IGiKbToolSetObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTool0Idx.put( key, dict );
		}
		int len = dict.size();
		IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
		Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbToolSetObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool1Idx( Short ToolId1 )
	{
		return( readToolSetByTool1Idx( ToolId1,
			false ) );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool1Idx( Short ToolId1,
		boolean forceRead )
	{
		final String S_ProcName = "readToolSetByTool1Idx";
		IGiKbToolSetByTool1IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool1IdxKey();
		key.setOptionalToolId1( ToolId1 );
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
		if( indexByTool1Idx == null ) {
			indexByTool1Idx = new HashMap< IGiKbToolSetByTool1IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( ( ! forceRead ) && indexByTool1Idx.containsKey( key ) ) {
			dict = indexByTool1Idx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolSetObj>();
			IGiKbToolSetObj obj;
			IGiKbToolSet[] recList = schema.getGiKbBackingStore().getTableToolSet().readDerivedByTool1Idx( null,
				ToolId1 );
			IGiKbToolSet rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getToolSetTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbToolSetObj realised = (IGiKbToolSetObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTool1Idx.put( key, dict );
		}
		int len = dict.size();
		IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
		Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbToolSetObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool2Idx( Short ToolId2 )
	{
		return( readToolSetByTool2Idx( ToolId2,
			false ) );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool2Idx( Short ToolId2,
		boolean forceRead )
	{
		final String S_ProcName = "readToolSetByTool2Idx";
		IGiKbToolSetByTool2IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool2IdxKey();
		key.setOptionalToolId2( ToolId2 );
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
		if( indexByTool2Idx == null ) {
			indexByTool2Idx = new HashMap< IGiKbToolSetByTool2IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( ( ! forceRead ) && indexByTool2Idx.containsKey( key ) ) {
			dict = indexByTool2Idx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolSetObj>();
			IGiKbToolSetObj obj;
			IGiKbToolSet[] recList = schema.getGiKbBackingStore().getTableToolSet().readDerivedByTool2Idx( null,
				ToolId2 );
			IGiKbToolSet rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getToolSetTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbToolSetObj realised = (IGiKbToolSetObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTool2Idx.put( key, dict );
		}
		int len = dict.size();
		IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
		Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbToolSetObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool3Idx( Short ToolId3 )
	{
		return( readToolSetByTool3Idx( ToolId3,
			false ) );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool3Idx( Short ToolId3,
		boolean forceRead )
	{
		final String S_ProcName = "readToolSetByTool3Idx";
		IGiKbToolSetByTool3IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool3IdxKey();
		key.setOptionalToolId3( ToolId3 );
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
		if( indexByTool3Idx == null ) {
			indexByTool3Idx = new HashMap< IGiKbToolSetByTool3IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( ( ! forceRead ) && indexByTool3Idx.containsKey( key ) ) {
			dict = indexByTool3Idx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolSetObj>();
			IGiKbToolSetObj obj;
			IGiKbToolSet[] recList = schema.getGiKbBackingStore().getTableToolSet().readDerivedByTool3Idx( null,
				ToolId3 );
			IGiKbToolSet rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getToolSetTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbToolSetObj realised = (IGiKbToolSetObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTool3Idx.put( key, dict );
		}
		int len = dict.size();
		IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
		Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbToolSetObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool4Idx( Short ToolId4 )
	{
		return( readToolSetByTool4Idx( ToolId4,
			false ) );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool4Idx( Short ToolId4,
		boolean forceRead )
	{
		final String S_ProcName = "readToolSetByTool4Idx";
		IGiKbToolSetByTool4IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool4IdxKey();
		key.setOptionalToolId4( ToolId4 );
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
		if( indexByTool4Idx == null ) {
			indexByTool4Idx = new HashMap< IGiKbToolSetByTool4IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( ( ! forceRead ) && indexByTool4Idx.containsKey( key ) ) {
			dict = indexByTool4Idx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolSetObj>();
			IGiKbToolSetObj obj;
			IGiKbToolSet[] recList = schema.getGiKbBackingStore().getTableToolSet().readDerivedByTool4Idx( null,
				ToolId4 );
			IGiKbToolSet rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getToolSetTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbToolSetObj realised = (IGiKbToolSetObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTool4Idx.put( key, dict );
		}
		int len = dict.size();
		IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
		Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbToolSetObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool5Idx( Short ToolId5 )
	{
		return( readToolSetByTool5Idx( ToolId5,
			false ) );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool5Idx( Short ToolId5,
		boolean forceRead )
	{
		final String S_ProcName = "readToolSetByTool5Idx";
		IGiKbToolSetByTool5IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool5IdxKey();
		key.setOptionalToolId5( ToolId5 );
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
		if( indexByTool5Idx == null ) {
			indexByTool5Idx = new HashMap< IGiKbToolSetByTool5IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( ( ! forceRead ) && indexByTool5Idx.containsKey( key ) ) {
			dict = indexByTool5Idx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolSetObj>();
			IGiKbToolSetObj obj;
			IGiKbToolSet[] recList = schema.getGiKbBackingStore().getTableToolSet().readDerivedByTool5Idx( null,
				ToolId5 );
			IGiKbToolSet rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getToolSetTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbToolSetObj realised = (IGiKbToolSetObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTool5Idx.put( key, dict );
		}
		int len = dict.size();
		IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
		Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbToolSetObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool6Idx( Short ToolId6 )
	{
		return( readToolSetByTool6Idx( ToolId6,
			false ) );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool6Idx( Short ToolId6,
		boolean forceRead )
	{
		final String S_ProcName = "readToolSetByTool6Idx";
		IGiKbToolSetByTool6IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool6IdxKey();
		key.setOptionalToolId6( ToolId6 );
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
		if( indexByTool6Idx == null ) {
			indexByTool6Idx = new HashMap< IGiKbToolSetByTool6IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( ( ! forceRead ) && indexByTool6Idx.containsKey( key ) ) {
			dict = indexByTool6Idx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolSetObj>();
			IGiKbToolSetObj obj;
			IGiKbToolSet[] recList = schema.getGiKbBackingStore().getTableToolSet().readDerivedByTool6Idx( null,
				ToolId6 );
			IGiKbToolSet rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getToolSetTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbToolSetObj realised = (IGiKbToolSetObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTool6Idx.put( key, dict );
		}
		int len = dict.size();
		IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
		Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbToolSetObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool7Idx( Short ToolId7 )
	{
		return( readToolSetByTool7Idx( ToolId7,
			false ) );
	}

	@Override
	public List<IGiKbToolSetObj> readToolSetByTool7Idx( Short ToolId7,
		boolean forceRead )
	{
		final String S_ProcName = "readToolSetByTool7Idx";
		IGiKbToolSetByTool7IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool7IdxKey();
		key.setOptionalToolId7( ToolId7 );
		Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
		if( indexByTool7Idx == null ) {
			indexByTool7Idx = new HashMap< IGiKbToolSetByTool7IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( ( ! forceRead ) && indexByTool7Idx.containsKey( key ) ) {
			dict = indexByTool7Idx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IGiKbToolSetObj>();
			IGiKbToolSetObj obj;
			IGiKbToolSet[] recList = schema.getGiKbBackingStore().getTableToolSet().readDerivedByTool7Idx( null,
				ToolId7 );
			IGiKbToolSet rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getToolSetTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbToolSetObj realised = (IGiKbToolSetObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTool7Idx.put( key, dict );
		}
		int len = dict.size();
		IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
		Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbToolSetObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbToolSetObj readCachedToolSetByIdIdx( short Id )
	{
		IGiKbToolSetObj obj = null;
		obj = readCachedToolSet( Id );
		return( obj );
	}

	@Override
	public IGiKbToolSetObj readCachedToolSetByNameIdx( String Name )
	{
		IGiKbToolSetObj obj = null;
		IGiKbToolSetByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByNameIdxKey();
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IGiKbToolSetObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getRec().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<IGiKbToolSetObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbToolSetObj> readCachedToolSetByTool0Idx( short ToolId0 )
	{
		final String S_ProcName = "readCachedToolSetByTool0Idx";
		IGiKbToolSetByTool0IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool0IdxKey();
		key.setRequiredToolId0( ToolId0 );
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>();
		if( indexByTool0Idx != null ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
			if( indexByTool0Idx.containsKey( key ) ) {
				dict = indexByTool0Idx.get( key );
				int len = dict.size();
				IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
				Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbToolSetObj obj;
			Iterator<IGiKbToolSetObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbToolSetObj> readCachedToolSetByTool1Idx( Short ToolId1 )
	{
		final String S_ProcName = "readCachedToolSetByTool1Idx";
		IGiKbToolSetByTool1IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool1IdxKey();
		key.setOptionalToolId1( ToolId1 );
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>();
		if( indexByTool1Idx != null ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
			if( indexByTool1Idx.containsKey( key ) ) {
				dict = indexByTool1Idx.get( key );
				int len = dict.size();
				IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
				Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbToolSetObj obj;
			Iterator<IGiKbToolSetObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbToolSetObj> readCachedToolSetByTool2Idx( Short ToolId2 )
	{
		final String S_ProcName = "readCachedToolSetByTool2Idx";
		IGiKbToolSetByTool2IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool2IdxKey();
		key.setOptionalToolId2( ToolId2 );
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>();
		if( indexByTool2Idx != null ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
			if( indexByTool2Idx.containsKey( key ) ) {
				dict = indexByTool2Idx.get( key );
				int len = dict.size();
				IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
				Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbToolSetObj obj;
			Iterator<IGiKbToolSetObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbToolSetObj> readCachedToolSetByTool3Idx( Short ToolId3 )
	{
		final String S_ProcName = "readCachedToolSetByTool3Idx";
		IGiKbToolSetByTool3IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool3IdxKey();
		key.setOptionalToolId3( ToolId3 );
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>();
		if( indexByTool3Idx != null ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
			if( indexByTool3Idx.containsKey( key ) ) {
				dict = indexByTool3Idx.get( key );
				int len = dict.size();
				IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
				Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbToolSetObj obj;
			Iterator<IGiKbToolSetObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbToolSetObj> readCachedToolSetByTool4Idx( Short ToolId4 )
	{
		final String S_ProcName = "readCachedToolSetByTool4Idx";
		IGiKbToolSetByTool4IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool4IdxKey();
		key.setOptionalToolId4( ToolId4 );
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>();
		if( indexByTool4Idx != null ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
			if( indexByTool4Idx.containsKey( key ) ) {
				dict = indexByTool4Idx.get( key );
				int len = dict.size();
				IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
				Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbToolSetObj obj;
			Iterator<IGiKbToolSetObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbToolSetObj> readCachedToolSetByTool5Idx( Short ToolId5 )
	{
		final String S_ProcName = "readCachedToolSetByTool5Idx";
		IGiKbToolSetByTool5IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool5IdxKey();
		key.setOptionalToolId5( ToolId5 );
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>();
		if( indexByTool5Idx != null ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
			if( indexByTool5Idx.containsKey( key ) ) {
				dict = indexByTool5Idx.get( key );
				int len = dict.size();
				IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
				Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbToolSetObj obj;
			Iterator<IGiKbToolSetObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbToolSetObj> readCachedToolSetByTool6Idx( Short ToolId6 )
	{
		final String S_ProcName = "readCachedToolSetByTool6Idx";
		IGiKbToolSetByTool6IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool6IdxKey();
		key.setOptionalToolId6( ToolId6 );
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>();
		if( indexByTool6Idx != null ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
			if( indexByTool6Idx.containsKey( key ) ) {
				dict = indexByTool6Idx.get( key );
				int len = dict.size();
				IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
				Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbToolSetObj obj;
			Iterator<IGiKbToolSetObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbToolSetObj> readCachedToolSetByTool7Idx( Short ToolId7 )
	{
		final String S_ProcName = "readCachedToolSetByTool7Idx";
		IGiKbToolSetByTool7IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool7IdxKey();
		key.setOptionalToolId7( ToolId7 );
		ArrayList<IGiKbToolSetObj> arrayList = new ArrayList<IGiKbToolSetObj>();
		if( indexByTool7Idx != null ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict;
			if( indexByTool7Idx.containsKey( key ) ) {
				dict = indexByTool7Idx.get( key );
				int len = dict.size();
				IGiKbToolSetObj arr[] = new IGiKbToolSetObj[len];
				Iterator<IGiKbToolSetObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbToolSetObj obj;
			Iterator<IGiKbToolSetObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbToolSetObj> cmp = new Comparator<IGiKbToolSetObj>() {
			@Override
			public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeToolSetByIdIdx( short Id )
	{
		IGiKbToolSetObj obj = readCachedToolSetByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeToolSetByNameIdx( String Name )
	{
		IGiKbToolSetObj obj = readCachedToolSetByNameIdx( Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeToolSetByTool0Idx( short ToolId0 )
	{
		final String S_ProcName = "deepDisposeToolSetByTool0Idx";
		IGiKbToolSetObj obj;
		List<IGiKbToolSetObj> arrayList = readCachedToolSetByTool0Idx( ToolId0 );
		if( arrayList != null )  {
			Iterator<IGiKbToolSetObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeToolSetByTool1Idx( Short ToolId1 )
	{
		final String S_ProcName = "deepDisposeToolSetByTool1Idx";
		IGiKbToolSetObj obj;
		List<IGiKbToolSetObj> arrayList = readCachedToolSetByTool1Idx( ToolId1 );
		if( arrayList != null )  {
			Iterator<IGiKbToolSetObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeToolSetByTool2Idx( Short ToolId2 )
	{
		final String S_ProcName = "deepDisposeToolSetByTool2Idx";
		IGiKbToolSetObj obj;
		List<IGiKbToolSetObj> arrayList = readCachedToolSetByTool2Idx( ToolId2 );
		if( arrayList != null )  {
			Iterator<IGiKbToolSetObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeToolSetByTool3Idx( Short ToolId3 )
	{
		final String S_ProcName = "deepDisposeToolSetByTool3Idx";
		IGiKbToolSetObj obj;
		List<IGiKbToolSetObj> arrayList = readCachedToolSetByTool3Idx( ToolId3 );
		if( arrayList != null )  {
			Iterator<IGiKbToolSetObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeToolSetByTool4Idx( Short ToolId4 )
	{
		final String S_ProcName = "deepDisposeToolSetByTool4Idx";
		IGiKbToolSetObj obj;
		List<IGiKbToolSetObj> arrayList = readCachedToolSetByTool4Idx( ToolId4 );
		if( arrayList != null )  {
			Iterator<IGiKbToolSetObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeToolSetByTool5Idx( Short ToolId5 )
	{
		final String S_ProcName = "deepDisposeToolSetByTool5Idx";
		IGiKbToolSetObj obj;
		List<IGiKbToolSetObj> arrayList = readCachedToolSetByTool5Idx( ToolId5 );
		if( arrayList != null )  {
			Iterator<IGiKbToolSetObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeToolSetByTool6Idx( Short ToolId6 )
	{
		final String S_ProcName = "deepDisposeToolSetByTool6Idx";
		IGiKbToolSetObj obj;
		List<IGiKbToolSetObj> arrayList = readCachedToolSetByTool6Idx( ToolId6 );
		if( arrayList != null )  {
			Iterator<IGiKbToolSetObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeToolSetByTool7Idx( Short ToolId7 )
	{
		final String S_ProcName = "deepDisposeToolSetByTool7Idx";
		IGiKbToolSetObj obj;
		List<IGiKbToolSetObj> arrayList = readCachedToolSetByTool7Idx( ToolId7 );
		if( arrayList != null )  {
			Iterator<IGiKbToolSetObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbToolSetObj updateToolSet( IGiKbToolSetObj Obj ) {
		IGiKbToolSetObj obj = Obj;
		schema.getGiKbBackingStore().getTableToolSet().updateToolSet( null,
			Obj.getToolSetRec() );
		obj = (IGiKbToolSetObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteToolSet( IGiKbToolSetObj Obj ) {
		IGiKbToolSetObj obj = Obj;
		schema.getGiKbBackingStore().getTableToolSet().deleteToolSet( null,
			obj.getToolSetRec() );
		Obj.forget();
	}

	@Override
	public void deleteToolSetByIdIdx( short Id )
	{
		IGiKbToolSetObj obj = readToolSet(Id);
		if( obj != null ) {
			IGiKbToolSetEditObj editObj = (IGiKbToolSetEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbToolSetEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeToolSetByIdIdx( Id );
	}

	@Override
	public void deleteToolSetByNameIdx( String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbToolSetByNameIdxKey,
				IGiKbToolSetObj >();
		}
		IGiKbToolSetByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByNameIdxKey();
		key.setRequiredName( Name );
		IGiKbToolSetObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByNameIdx( null,
				Name );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByNameIdx( null,
				Name );
		}
		deepDisposeToolSetByNameIdx( Name );
	}

	@Override
	public void deleteToolSetByTool0Idx( short ToolId0 )
	{
		IGiKbToolSetByTool0IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool0IdxKey();
		key.setRequiredToolId0( ToolId0 );
		if( indexByTool0Idx == null ) {
			indexByTool0Idx = new HashMap< IGiKbToolSetByTool0IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( indexByTool0Idx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict = indexByTool0Idx.get( key );
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool0Idx( null,
				ToolId0 );
			Iterator<IGiKbToolSetObj> iter = dict.values().iterator();
			IGiKbToolSetObj obj;
			List<IGiKbToolSetObj> toForget = new LinkedList<IGiKbToolSetObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTool0Idx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool0Idx( null,
				ToolId0 );
		}
		deepDisposeToolSetByTool0Idx( ToolId0 );
	}

	@Override
	public void deleteToolSetByTool1Idx( Short ToolId1 )
	{
		IGiKbToolSetByTool1IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool1IdxKey();
		key.setOptionalToolId1( ToolId1 );
		if( indexByTool1Idx == null ) {
			indexByTool1Idx = new HashMap< IGiKbToolSetByTool1IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( indexByTool1Idx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict = indexByTool1Idx.get( key );
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool1Idx( null,
				ToolId1 );
			Iterator<IGiKbToolSetObj> iter = dict.values().iterator();
			IGiKbToolSetObj obj;
			List<IGiKbToolSetObj> toForget = new LinkedList<IGiKbToolSetObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTool1Idx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool1Idx( null,
				ToolId1 );
		}
		deepDisposeToolSetByTool1Idx( ToolId1 );
	}

	@Override
	public void deleteToolSetByTool2Idx( Short ToolId2 )
	{
		IGiKbToolSetByTool2IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool2IdxKey();
		key.setOptionalToolId2( ToolId2 );
		if( indexByTool2Idx == null ) {
			indexByTool2Idx = new HashMap< IGiKbToolSetByTool2IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( indexByTool2Idx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict = indexByTool2Idx.get( key );
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool2Idx( null,
				ToolId2 );
			Iterator<IGiKbToolSetObj> iter = dict.values().iterator();
			IGiKbToolSetObj obj;
			List<IGiKbToolSetObj> toForget = new LinkedList<IGiKbToolSetObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTool2Idx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool2Idx( null,
				ToolId2 );
		}
		deepDisposeToolSetByTool2Idx( ToolId2 );
	}

	@Override
	public void deleteToolSetByTool3Idx( Short ToolId3 )
	{
		IGiKbToolSetByTool3IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool3IdxKey();
		key.setOptionalToolId3( ToolId3 );
		if( indexByTool3Idx == null ) {
			indexByTool3Idx = new HashMap< IGiKbToolSetByTool3IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( indexByTool3Idx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict = indexByTool3Idx.get( key );
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool3Idx( null,
				ToolId3 );
			Iterator<IGiKbToolSetObj> iter = dict.values().iterator();
			IGiKbToolSetObj obj;
			List<IGiKbToolSetObj> toForget = new LinkedList<IGiKbToolSetObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTool3Idx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool3Idx( null,
				ToolId3 );
		}
		deepDisposeToolSetByTool3Idx( ToolId3 );
	}

	@Override
	public void deleteToolSetByTool4Idx( Short ToolId4 )
	{
		IGiKbToolSetByTool4IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool4IdxKey();
		key.setOptionalToolId4( ToolId4 );
		if( indexByTool4Idx == null ) {
			indexByTool4Idx = new HashMap< IGiKbToolSetByTool4IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( indexByTool4Idx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict = indexByTool4Idx.get( key );
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool4Idx( null,
				ToolId4 );
			Iterator<IGiKbToolSetObj> iter = dict.values().iterator();
			IGiKbToolSetObj obj;
			List<IGiKbToolSetObj> toForget = new LinkedList<IGiKbToolSetObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTool4Idx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool4Idx( null,
				ToolId4 );
		}
		deepDisposeToolSetByTool4Idx( ToolId4 );
	}

	@Override
	public void deleteToolSetByTool5Idx( Short ToolId5 )
	{
		IGiKbToolSetByTool5IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool5IdxKey();
		key.setOptionalToolId5( ToolId5 );
		if( indexByTool5Idx == null ) {
			indexByTool5Idx = new HashMap< IGiKbToolSetByTool5IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( indexByTool5Idx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict = indexByTool5Idx.get( key );
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool5Idx( null,
				ToolId5 );
			Iterator<IGiKbToolSetObj> iter = dict.values().iterator();
			IGiKbToolSetObj obj;
			List<IGiKbToolSetObj> toForget = new LinkedList<IGiKbToolSetObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTool5Idx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool5Idx( null,
				ToolId5 );
		}
		deepDisposeToolSetByTool5Idx( ToolId5 );
	}

	@Override
	public void deleteToolSetByTool6Idx( Short ToolId6 )
	{
		IGiKbToolSetByTool6IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool6IdxKey();
		key.setOptionalToolId6( ToolId6 );
		if( indexByTool6Idx == null ) {
			indexByTool6Idx = new HashMap< IGiKbToolSetByTool6IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( indexByTool6Idx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict = indexByTool6Idx.get( key );
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool6Idx( null,
				ToolId6 );
			Iterator<IGiKbToolSetObj> iter = dict.values().iterator();
			IGiKbToolSetObj obj;
			List<IGiKbToolSetObj> toForget = new LinkedList<IGiKbToolSetObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTool6Idx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool6Idx( null,
				ToolId6 );
		}
		deepDisposeToolSetByTool6Idx( ToolId6 );
	}

	@Override
	public void deleteToolSetByTool7Idx( Short ToolId7 )
	{
		IGiKbToolSetByTool7IdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newByTool7IdxKey();
		key.setOptionalToolId7( ToolId7 );
		if( indexByTool7Idx == null ) {
			indexByTool7Idx = new HashMap< IGiKbToolSetByTool7IdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbToolSetObj > >();
		}
		if( indexByTool7Idx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbToolSetObj> dict = indexByTool7Idx.get( key );
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool7Idx( null,
				ToolId7 );
			Iterator<IGiKbToolSetObj> iter = dict.values().iterator();
			IGiKbToolSetObj obj;
			List<IGiKbToolSetObj> toForget = new LinkedList<IGiKbToolSetObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTool7Idx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableToolSet().deleteToolSetByTool7Idx( null,
				ToolId7 );
		}
		deepDisposeToolSetByTool7Idx( ToolId7 );
	}
}
